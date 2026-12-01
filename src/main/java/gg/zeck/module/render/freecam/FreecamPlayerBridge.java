package gg.zeck.module.render.freecam;

import gg.zeck.mapping.mappings.MFreecamPlayerBridge;
import gg.zeck.wrapper.Wrapper;

public class FreecamPlayerBridge
extends Wrapper {
    public void setCloakZ(double z) {
        MFreecamPlayerBridge.A(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I, z);
    }

    public double getPreviousCloakZ() {
        return MFreecamPlayerBridge.Z(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }

    public void setPreviousCloakZ(double z) {
        MFreecamPlayerBridge.d(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I, z);
    }

    public double getPreviousCloakY() {
        return MFreecamPlayerBridge.m(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }

    public double getCloakY() {
        return MFreecamPlayerBridge.Y(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }

    public double getPreviousCloakX() {
        return MFreecamPlayerBridge.C(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }

    public void setCloakX(double x) {
        MFreecamPlayerBridge.c(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I, x);
    }

    public double getCloakX() {
        return MFreecamPlayerBridge.T(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }

    public void setPreviousCloakY(double y) {
        MFreecamPlayerBridge.E(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I, y);
    }

    public void setCloakY(double y) {
        MFreecamPlayerBridge.n(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I, y);
    }

    public void resetBobbingState() {
        MFreecamPlayerBridge.m$src$V$n8prsk(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }

    public void setPreviousCloakX(double x) {
        MFreecamPlayerBridge.y(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I, x);
    }

    public FreecamPlayerBridge(Object object) {
        super(object);
    }

    public double getCloakZ() {
        return MFreecamPlayerBridge.l(FreecamPlayerBridge.zeckInstance.getMappings().w, this.I);
    }
}
