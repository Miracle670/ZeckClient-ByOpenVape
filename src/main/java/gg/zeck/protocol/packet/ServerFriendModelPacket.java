package gg.zeck.protocol.packet;

import gg.zeck.friend.FriendModel;
import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.ZeusSerializablePacket;

public class ServerFriendModelPacket
implements ZeusSerializablePacket {
    private FriendModel friend;

    @Override
    public void o(ZeusPacketBuffer zeusPacketBuffer) {
        this.friend.writeTo(zeusPacketBuffer);
    }

    public FriendModel getFriend() {
        return this.friend;
    }

    public ServerFriendModelPacket(FriendModel friend) {
        this.friend = friend;
    }

    public ServerFriendModelPacket() {
    }

    @Override
    public void S(ZeusPacketBuffer zeusPacketBuffer) {
        this.friend = new FriendModel(zeusPacketBuffer);
    }
}
