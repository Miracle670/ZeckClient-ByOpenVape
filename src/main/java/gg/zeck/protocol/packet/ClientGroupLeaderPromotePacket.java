package gg.zeck.protocol.packet;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.ClientGroupLeaderPromoteResponsePacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;

public class ClientGroupLeaderPromotePacket
extends ZeusTrackedPacket<ClientGroupLeaderPromoteResponsePacket> {
    private long U;

    @Override
    public void x(ZeusPacketBuffer zeusPacketBuffer) {
        this.U = zeusPacketBuffer.readLong();
    }

    public ClientGroupLeaderPromotePacket(UserModel userModel) {
        this.U = userModel.getId();
    }

    public ClientGroupLeaderPromotePacket() {
    }

    public long d() {
        return this.U;
    }

    @Override
    public void T(ZeusPacketBuffer zeusPacketBuffer) {
        zeusPacketBuffer.writeLong(this.U);
    }
}

