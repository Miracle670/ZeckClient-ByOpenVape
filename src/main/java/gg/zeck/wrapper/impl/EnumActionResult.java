package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class EnumActionResult
extends Wrapper {
    public EnumActionResult(Object actionResultHandle) {
        super(actionResultHandle);
    }

    public static EnumActionResult pass() {
        return new EnumActionResult(EnumActionResult.zeckInstance.getMappingsMapperCompat().enumActionResult.getPass());
    }

    public static EnumActionResult fail() {
        return new EnumActionResult(EnumActionResult.zeckInstance.getMappingsMapperCompat().enumActionResult.getFail());
    }

    public static EnumActionResult success() {
        return new EnumActionResult(EnumActionResult.zeckInstance.getMappingsMapperCompat().enumActionResult.getSuccess());
    }
}
