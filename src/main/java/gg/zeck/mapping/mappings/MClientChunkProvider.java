package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import java.util.List;

public class MClientChunkProvider
extends Mapping {
    private static final String CHUNK_LISTING_FIELD_NAME = "chunkListing";
    private final MappingField chunkListingField;

    public MClientChunkProvider() {
        super(MappedClasses.le);
        this.chunkListingField = this.J(CHUNK_LISTING_FIELD_NAME, true, List.class);
    }

    public List getChunkListing(Object clientChunkProvider) {
        return (List)this.chunkListingField.getObject(clientChunkProvider);
    }
}

