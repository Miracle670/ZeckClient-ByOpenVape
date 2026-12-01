package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class Util
extends Wrapper {
    public static long glfwGetCurrentContext() {
        return Util.zeckInstance.getMappingsMapperCompat().Rf.glfwGetCurrentContext();
    }

    public Util(Object wrappedObject) {
        super(wrappedObject);
    }

    public static void glfwPollEvents() {
        Util.zeckInstance.getMappingsMapperCompat().Rf.glfwPollEvents();
    }
}
