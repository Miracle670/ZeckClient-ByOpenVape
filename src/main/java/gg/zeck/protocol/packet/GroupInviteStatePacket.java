package gg.zeck.protocol.packet;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.GroupInviteStateResponsePacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;

public class GroupInviteStatePacket
extends ZeusTrackedPacket<GroupInviteStateResponsePacket> {
    private boolean acceptInvite;
    private long userId;

    public GroupInviteStatePacket() {
    }

    public long getUserId() {
        return this.userId;
    }

    public boolean isAcceptInvite() {
        return this.acceptInvite;
    }

    @Override
    public void T(ZeusPacketBuffer zeusPacketBuffer) {
        zeusPacketBuffer.writeLong(this.userId);
        zeusPacketBuffer.writeBoolean(this.acceptInvite);
    }

    @Override
    public void x(ZeusPacketBuffer zeusPacketBuffer) {
        this.userId = zeusPacketBuffer.readLong();
        this.acceptInvite = zeusPacketBuffer.readBoolean();
    }

    public GroupInviteStatePacket(UserModel userModel, boolean acceptInvite) {
        this.userId = userModel.getId();
        this.acceptInvite = acceptInvite;
    }
}
