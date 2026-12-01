package gg.zeck.protocol.packet;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.ClientGroupLeaderKickResponsePacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;

public class ClientGroupLeaderKickPacket
extends ZeusTrackedPacket<ClientGroupLeaderKickResponsePacket> {
    private long f;

    @Override
    public void T(ZeusPacketBuffer zeusPacketBuffer) {
        zeusPacketBuffer.writeLong(this.f);
    }

    public ClientGroupLeaderKickPacket() {
    }

    @Override
    public void x(ZeusPacketBuffer zeusPacketBuffer) {
        this.f = zeusPacketBuffer.readLong();
    }

    public long H() {
        return this.f;
    }

    public ClientGroupLeaderKickPacket(UserModel userModel) {
        this.f = userModel.getId();
    }
}

