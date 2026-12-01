package gg.zeck.protocol.packet;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.FriendDeleteResponsePacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;

public class FriendDeletePacket
extends ZeusTrackedPacket<FriendDeleteResponsePacket> {
    private UserModel user;

    public FriendDeletePacket() {
    }

    @Override
    public void x(ZeusPacketBuffer zeusPacketBuffer) {
        this.user = new UserModel(zeusPacketBuffer);
    }

    @Override
    public void T(ZeusPacketBuffer zeusPacketBuffer) {
        this.user.writeTo(zeusPacketBuffer);
    }

    public FriendDeletePacket(UserModel user) {
        this.user = user;
    }

    public UserModel getUser() {
        return this.user;
    }
}
