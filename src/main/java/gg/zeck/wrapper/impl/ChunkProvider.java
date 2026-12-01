package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ChunkProvider
extends Wrapper {
    public boolean isChunkLoaded(int chunkX, int chunkZ) {
        return ChunkProvider.zeckInstance.getMappingsMapperCompat().chunkProvider
                .chunkExists(this.I, chunkX, chunkZ);
    }

    public ChunkProvider(Object chunkProviderHandle) {
        super(chunkProviderHandle);
    }
}
