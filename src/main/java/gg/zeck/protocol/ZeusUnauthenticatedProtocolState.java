package gg.zeck.protocol;

import gg.zeck.protocol.ZeusPacketDirection;
import gg.zeck.protocol.ZeusProtocolState;
import gg.zeck.protocol.packet.AuthenticationPacket;
import gg.zeck.protocol.packet.AuthenticationResponsePacket;
import gg.zeck.protocol.packet.HandshakePacket;
import gg.zeck.protocol.packet.HandshakeResponsePacket;

final class ZeusUnauthenticatedProtocolState {
    private final ZeusProtocolState state;

    private ZeusUnauthenticatedProtocolState(ZeusProtocolState state) {
        this.state = state;
        this.registerPacket(ZeusPacketDirection.SERVER, HandshakePacket.class);
        this.registerPacket(ZeusPacketDirection.CLIENT, HandshakeResponsePacket.class);
        this.registerPacket(ZeusPacketDirection.SERVER, AuthenticationPacket.class);
        this.registerPacket(ZeusPacketDirection.CLIENT, AuthenticationResponsePacket.class);
    }

    static void register(ZeusProtocolState state) {
        new ZeusUnauthenticatedProtocolState(state);
    }

    private void registerPacket(ZeusPacketDirection direction, Class<? extends gg.zeck.protocol.packet.ZeusSerializablePacket> packetClass) {
        this.state.registerPacket(direction, packetClass);
    }
}
