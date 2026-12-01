package gg.zeck.protocol.packet;

import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.HeartbeatResponsePacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;

public class HeartbeatPacket
extends ZeusTrackedPacket<HeartbeatResponsePacket> {
    @Override
    public void x(ZeusPacketBuffer zeusPacketBuffer) {
    }

    @Override
    public void T(ZeusPacketBuffer zeusPacketBuffer) {
    }
}

