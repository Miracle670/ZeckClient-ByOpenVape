package gg.zeck.protocol.packet;

import gg.zeck.protocol.ZeusPacketBuffer;
import gg.zeck.protocol.packet.GroupChatResponsePacket;
import gg.zeck.protocol.packet.ZeusTrackedPacket;

public class GroupChatPacket
extends ZeusTrackedPacket<GroupChatResponsePacket> {
    private String message;

    public GroupChatPacket(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }

    public GroupChatPacket() {
    }

    @Override
    public void x(ZeusPacketBuffer gx_12) {
        this.message = gx_12.readString(255);
    }

    @Override
    public void T(ZeusPacketBuffer gx_12) {
        gx_12.writeString(this.message);
    }
}
