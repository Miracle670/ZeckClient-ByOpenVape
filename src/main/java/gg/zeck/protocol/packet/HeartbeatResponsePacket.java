package gg.zeck.protocol.packet;

import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.HeartbeatPacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;
import org.jetbrains.annotations.Nullable;

public class HeartbeatResponsePacket
extends ZeusTrackedPacket<HeartbeatPacket> {
    @Override
    public void T(ZeusPacketBuffer gx_12) {
    }

    public HeartbeatResponsePacket(@Nullable HeartbeatPacket tW) {
        super(tW);
    }

    @Override
    public void x(ZeusPacketBuffer gx_12) {
    }

    public HeartbeatResponsePacket() {
    }
}

