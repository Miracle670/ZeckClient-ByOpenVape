package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MLaunchClassLoader;
import gg.zeck.wrapper.Wrapper;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LaunchClassLoader
extends Wrapper {
    public static LaunchClassLoader getLaunchClassLoader() {
        return new LaunchClassLoader(LaunchClassLoader.zeckInstance.getMappingsMapperCompat().C4.getInstance());
    }

    public LaunchClassLoader(Object object) {
        super(object);
    }

    public Set getClassLoaderExceptions() {
        if (ForgeVersion.MC_1_16_5.d()) {
            return new HashSet();
        }
        return MLaunchClassLoader.l(LaunchClassLoader.zeckInstance.getMappingsMapperCompat().C4, this.I);
    }

    public Map cachedClasses() {
        if (ForgeVersion.MC_1_16_5.d()) {
            return new HashMap();
        }
        return LaunchClassLoader.zeckInstance.getMappingsMapperCompat().C4.cachedClasses(this.I);
    }

    public boolean supportsLegacyClassCache() {
        return LaunchClassLoader.zeckInstance.getMappingsMapperCompat().C4.supportsLegacyClassCache();
    }

}

