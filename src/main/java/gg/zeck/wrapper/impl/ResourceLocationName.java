package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ResourceLocationName
extends Wrapper {
    public String getFriendlyReport(ResourceLocationKey resourceKey) {
        return ResourceLocationName.zeckInstance.getMappingsMapperCompat().resourceLocationName
                .getFriendlyReport(this.I, resourceKey.getObject());
    }

    public String getCompleteReport() {
        return ResourceLocationName.zeckInstance.getMappingsMapperCompat().resourceLocationName
                .getCompleteReport(this.I);
    }

    public ResourceLocationName(Object reportHandle) {
        super(reportHandle);
    }
}
