package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.MappingMethodBuilder;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MNetHandlerPlayClient
extends Mapping {
    private final MappingMethod handleEntityTeleportMethod;

    public static void handleEntityTeleport(MNetHandlerPlayClient mapping, Object packetListenerHandle, Object teleportPacketHandle) {
        mapping.invokeHandleEntityTeleport(packetListenerHandle, teleportPacketHandle);
    }

    public MNetHandlerPlayClient() {
        super(MappedClasses.Df);
        Class[] parameterTypes = new Class[]{MappedClasses.s};
        Class<Void> returnType = Void.TYPE;
        String methodName = "handleEntityTeleport";
        MNetHandlerPlayClient mapping = this;
        this.handleEntityTeleportMethod = ((MappingMethodBuilder)((MappingMethodBuilder)mapping.methodBuilder(methodName, returnType, parameterTypes).setNameForVersion(ForgeVersion.MC_1_16_5.n(), "handleTeleportEntity")).setOwnerClassForVersion(ForgeVersion.MC_1_21_4.n(), MappedClasses.z2)).buildMethod();
    }

    private void invokeHandleEntityTeleport(Object packetListenerHandle, Object teleportPacketHandle) {
        this.handleEntityTeleportMethod.invokeVoid(packetListenerHandle, teleportPacketHandle);
    }
}

