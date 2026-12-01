package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MDirectionAxis;
import gg.zeck.wrapper.Wrapper;

public class DirectionAxis
extends Wrapper {
    public static DirectionAxis x() {
        return new DirectionAxis(MDirectionAxis.getX(DirectionAxis.zeckInstance.getMappingsMapperCompat().directionAxis));
    }

    public static DirectionAxis y() {
        return new DirectionAxis(MDirectionAxis.getY(DirectionAxis.zeckInstance.getMappingsMapperCompat().directionAxis));
    }

    public DirectionAxis(Object handle) {
        super(handle);
    }

    public double choose(double x, double y, double z) {
        return DirectionAxis.zeckInstance.getMappingsMapperCompat().directionAxis.choose(this.I, x, y, z);
    }
}
