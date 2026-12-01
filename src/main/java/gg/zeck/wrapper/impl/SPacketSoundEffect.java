package gg.zeck.wrapper.impl;

public class SPacketSoundEffect
extends Packet {

    public SPacketSoundEffect(Object handle) {
        super(handle);
    }

    public String getParticleName() {
        if (ForgeVersion.MC_1_8_9.d()) {
            return new EnumParticleTypes(SPacketSoundEffect.zeckInstance.getMappings().Cs.getParticleType(this.I)).K();
        }
        return SPacketSoundEffect.zeckInstance.getMappings().Cs.getLegacyParticleName(this.I);
    }

    public double getZ() {
        return SPacketSoundEffect.zeckInstance.getMappings().Cs.getZ(this.I);
    }

    public double getX() {
        return SPacketSoundEffect.zeckInstance.getMappings().Cs.getX(this.I);
    }

    public double getY() {
        return SPacketSoundEffect.zeckInstance.getMappings().Cs.getY(this.I);
    }
}

