cmake_minimum_required(VERSION 3.21)
project(ZeckNative VERSION 1.0 LANGUAGES C CXX RC)

# 附件 exe 命名版本号（由 Gradle 以 -DZECK_VERSION=... 传入），用于输出
# Zeck-v<VERSION>.exe。未传入时回退默认，避免生成空版本名。
if(NOT DEFINED ZECK_VERSION OR ZECK_VERSION STREQUAL "")
    set(ZECK_VERSION "4.21")
endif()

if(NOT WIN32)
    message(FATAL_ERROR "ZeckNative is a Windows-only test bridge")
endif()
if(NOT MSVC)
    message(FATAL_ERROR "The audited test bridge requires the MSVC x64 toolchain")
endif()
if(NOT CMAKE_SIZEOF_VOID_P EQUAL 8)
    message(FATAL_ERROR "Only x64 Minecraft/JVM targets are supported")
endif()

set(ZECK_JAVA_HOME "$ENV{JAVA_HOME}" CACHE PATH "JDK containing JNI/JVMTI headers")
if(NOT ZECK_JAVA_HOME)
    foreach(candidate
            "C:/Program Files/Java/jdk1.8.0_301"
            "C:/Program Files/Java/jdk-17")
        if(EXISTS "${candidate}/include/jni.h")
            set(ZECK_JAVA_HOME "${candidate}")
            break()
        endif()
    endforeach()
endif()

find_path(ZECK_JNI_INCLUDE jni.h
        HINTS "${ZECK_JAVA_HOME}/include" REQUIRED)
find_path(ZECK_JNI_MD_INCLUDE jni_md.h
        HINTS "${ZECK_JAVA_HOME}/include/win32" REQUIRED)
find_path(ZECK_JVMTI_INCLUDE jvmti.h
        HINTS "${ZECK_JAVA_HOME}/include" REQUIRED)

set(ZECK_PRODUCT_JAR "" CACHE FILEPATH
        "Recovered product JAR embedded into ZeckNative.dll")
if(NOT ZECK_PRODUCT_JAR OR NOT EXISTS "${ZECK_PRODUCT_JAR}")
    message(FATAL_ERROR
            "ZECK_PRODUCT_JAR must name an existing recovered product JAR")
endif()
get_filename_component(ZECK_PRODUCT_JAR
        "${ZECK_PRODUCT_JAR}" ABSOLUTE)
file(TO_CMAKE_PATH "${ZECK_PRODUCT_JAR}" ZECK_PRODUCT_JAR_RC_PATH)
configure_file(payload.rc.in generated/payload.rc @ONLY)
set_property(SOURCE "${CMAKE_CURRENT_BINARY_DIR}/generated/payload.rc"
        APPEND PROPERTY OBJECT_DEPENDS "${ZECK_PRODUCT_JAR}")

add_library(ZeckNative SHARED
        dllmain.c
        loader_bootstrap.c
        native_bridge.c
        reflective_loader.c
        "${CMAKE_CURRENT_BINARY_DIR}/generated/payload.rc")
# The reflective loader executes before its imports are resolved and must not
# touch the CRT prologue that DllMainCRTStartup would have installed.
set_source_files_properties(reflective_loader.c PROPERTIES COMPILE_OPTIONS "/GS-")
target_include_directories(ZeckNative PRIVATE
        "${CMAKE_CURRENT_SOURCE_DIR}"
        "${ZECK_JNI_INCLUDE}"
        "${ZECK_JNI_MD_INCLUDE}"
        "${ZECK_JVMTI_INCLUDE}")
target_compile_definitions(ZeckNative PRIVATE
        WIN32_LEAN_AND_MEAN
        _CRT_SECURE_NO_WARNINGS)
target_compile_options(ZeckNative PRIVATE /W4 /utf-8)
target_link_libraries(ZeckNative PRIVATE user32 ws2_32)

# GUI loader (upstream ZeckLoader): process selection -> inject. The only
# shipped artifact is this single-file exe with the product DLL embedded.
# NOTE: sources are collected via file(GLOB) instead of being listed inside
# add_executable(); a CMake 4.3 VS-generator quirk misclassifies .cpp sources
# that share a target with configure_file()-generated .rc sources as <None>.
set(ZECK_LOADER_GUI_DIR "${CMAKE_CURRENT_SOURCE_DIR}/loader_gui")
file(GLOB ZECK_LOADER_GUI_SOURCES
        CONFIGURE_DEPENDS
        "${ZECK_LOADER_GUI_DIR}/*.cpp"
        "${ZECK_LOADER_GUI_DIR}/*.h"
)
add_executable(ZeckLoaderGui WIN32
        ${ZECK_LOADER_GUI_SOURCES}
        "${CMAKE_CURRENT_SOURCE_DIR}/injector.c"
        "${ZECK_LOADER_GUI_DIR}/assets.rc"
        "${ZECK_LOADER_GUI_DIR}/icon.rc"
        "${ZECK_LOADER_GUI_DIR}/app.manifest"
)
target_compile_features(ZeckLoaderGui PRIVATE cxx_std_17)
target_compile_definitions(ZeckLoaderGui PRIVATE
        WIN32_LEAN_AND_MEAN
        UNICODE _UNICODE NOMINMAX
        _CRT_SECURE_NO_WARNINGS)
target_compile_options(ZeckLoaderGui PRIVATE /W4 /permissive- /utf-8)
target_link_libraries(ZeckLoaderGui PRIVATE
        gdiplus
        winhttp
        shell32
        shlwapi
        ws2_32
)
target_include_directories(ZeckLoaderGui PRIVATE "${CMAKE_CURRENT_SOURCE_DIR}/loader_gui" "${CMAKE_CURRENT_SOURCE_DIR}")

# Embed ZeckNative.dll into the GUI loader for single-file operation.
# The loader extracts resource 422 (RCDATA) to a temp file when no DLL sits
# beside the exe (see ControllerModel::materializeEmbeddedDll).
set(ZECK_LOADER_GUI_DLL_RC
        "${CMAKE_CURRENT_BINARY_DIR}/generated/loader_gui_dll.rc")
add_custom_command(
        OUTPUT "${ZECK_LOADER_GUI_DLL_RC}"
        COMMAND "${CMAKE_COMMAND}"
                "-DDLL_PATH=$<TARGET_FILE:ZeckNative>"
                "-DRC_OUT=${ZECK_LOADER_GUI_DLL_RC}"
                -P "${CMAKE_CURRENT_SOURCE_DIR}/embed_dll.cmake"
        DEPENDS ZeckNative
        COMMENT "Embedding ZeckNative.dll into the GUI loader")
target_sources(ZeckLoaderGui PRIVATE "${ZECK_LOADER_GUI_DLL_RC}")

include(CTest)
if(BUILD_TESTING)
    add_executable(ZeckBootstrapTest
            tests/loader_bootstrap_test.c
            loader_bootstrap.c)
    target_include_directories(ZeckBootstrapTest PRIVATE
            "${CMAKE_CURRENT_SOURCE_DIR}")
    target_compile_definitions(ZeckBootstrapTest PRIVATE
            WIN32_LEAN_AND_MEAN
            _CRT_SECURE_NO_WARNINGS)
    target_compile_options(ZeckBootstrapTest PRIVATE /W4 /utf-8)
    target_link_libraries(ZeckBootstrapTest PRIVATE ws2_32)
    add_test(NAME ZeckBootstrapStandalone
            COMMAND ZeckBootstrapTest standalone)
    add_test(NAME ZeckBootstrapHandoff COMMAND ZeckBootstrapTest)
    add_test(NAME ZeckBootstrapRejectsInvalid
            COMMAND ZeckBootstrapTest invalid)
    add_test(NAME ZeckBootstrapHandedHandle
            COMMAND ZeckBootstrapTest handles)

    # Loader GUI language selection: reads the product's saved language from
    # .zeckclient\config.json and must fall back to Chinese on every failure.
    add_executable(ZeckLoaderStringsTest
            tests/loader_strings_test.cpp
            loader_gui/loader_strings.cpp)
    target_include_directories(ZeckLoaderStringsTest PRIVATE
            "${CMAKE_CURRENT_SOURCE_DIR}/loader_gui")
    target_compile_definitions(ZeckLoaderStringsTest PRIVATE
            WIN32_LEAN_AND_MEAN
            _CRT_SECURE_NO_WARNINGS)
    target_compile_options(ZeckLoaderStringsTest PRIVATE /W4 /utf-8)
    add_test(NAME ZeckLoaderStrings COMMAND ZeckLoaderStringsTest)
endif()

set_property(TARGET ZeckNative ZeckLoaderGui
        PROPERTY
        MSVC_RUNTIME_LIBRARY "MultiThreaded$<$<CONFIG:Debug>:Debug>DLL")

set_target_properties(ZeckNative PROPERTIES
        OUTPUT_NAME "ZeckNative")
set_target_properties(ZeckLoaderGui PROPERTIES
        OUTPUT_NAME "Zeck-v${ZECK_VERSION}")

set_target_properties(ZeckNative ZeckLoaderGui PROPERTIES
        RUNTIME_OUTPUT_DIRECTORY "${CMAKE_BINARY_DIR}/dist")
foreach(configuration Debug Release RelWithDebInfo MinSizeRel)
    string(TOUPPER "${configuration}" configuration_upper)
    set_target_properties(ZeckNative ZeckLoaderGui PROPERTIES
            RUNTIME_OUTPUT_DIRECTORY_${configuration_upper}
            "${CMAKE_BINARY_DIR}/dist")
endforeach()
