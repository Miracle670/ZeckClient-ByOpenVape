#ifndef ZECK_NATIVE_H
#define ZECK_NATIVE_H

#ifndef WIN32_LEAN_AND_MEAN
#define WIN32_LEAN_AND_MEAN
#endif
#include <windows.h>
#include <jni.h>
#include <jvmti.h>

#ifdef __cplusplus
extern "C" {
#endif

extern JavaVM *g_vm;
extern jvmtiEnv *g_jvmti;
extern HMODULE g_module;

void zeck_log(const wchar_t *format, ...);
void zeck_log_pending_exception(JNIEnv *env, const wchar_t *context);
jint zeck_initialize_jvmti(JavaVM *vm);
jint zeck_register_native_bridge(JNIEnv *env, jclass bridge_class);
void zeck_release_native_bridge(JNIEnv *env);

#ifdef __cplusplus
}
#endif

#endif
