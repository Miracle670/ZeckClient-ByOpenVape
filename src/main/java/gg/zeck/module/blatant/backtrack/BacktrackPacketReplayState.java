package gg.zeck.module.blatant.backtrack;

import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.Packet;
import gg.zeck.wrapper.impl.SPacketDestroyEntities;

public class BacktrackPacketReplayState
extends Packet {
    public BacktrackPacketReplayState(Object handle) {
        super(handle);
    }

    public int[] getDestroyedEntityIds() {
        if (ForgeVersion.MC_1_21_4.d()) {
            SPacketDestroyEntities destroyPacket = new SPacketDestroyEntities(BacktrackPacketReplayState.zeckInstance.getMappingsMapperCompat().Rt.getEntityIdsContainer(this.I));
            return destroyPacket.getEntityIds();
        }
        return BacktrackPacketReplayState.zeckInstance.getMappingsMapperCompat().Rt.getEntityIds(this.I);
    }
}
