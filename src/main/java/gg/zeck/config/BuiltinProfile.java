package gg.zeck.config;

import gg.zeck.Zeck;
import gg.zeck.config.ModuleProfileMetadataCodec;
import gg.zeck.config.Profile;
import gg.zeck.manager.ModManager;
import gg.zeck.module.Mod;
import gg.zeck.ui.click.component.GuiComponent;
import java.util.ArrayList;

public abstract class BuiltinProfile
extends Profile {
    private static final String CLIENT_VERSION;
    private static GuiComponent[] sharedGuiComponents;

    private static void clearSelectedModules() {
        ModuleProfileMetadataCodec metadataCodec = Zeck.INSTANCE.getModuleProfileMetadataCodec();
        for (Mod module : new ArrayList<Mod>(metadataCodec.getSelectedModules())) {
            metadataCodec.removeModule(module);
        }
    }

    public static GuiComponent[] getSharedGuiComponents() {
        return sharedGuiComponents;
    }

    public final BuiltinProfile applyPreset() {
        BuiltinProfile.clearSelectedModules();
        this.configureModules();
        this.captureCurrentState();
        return this;
    }

    protected final void selectModule(Class<? extends Mod> moduleClass) {
        ModManager modManager = Zeck.INSTANCE.getModManager();
        Mod module = modManager.getMod(moduleClass);
        if (module == null) {
            return;
        }
        Zeck.INSTANCE.getModuleProfileMetadataCodec().addModule(module);
    }

    protected abstract void configureModules();

    protected BuiltinProfile(String name) {
        super(name, CLIENT_VERSION);
    }

    public abstract boolean isApplicable();


    static {
        BuiltinProfile.setSharedGuiComponents(null);
        CLIENT_VERSION = "4.21";
    }

    public static void setSharedGuiComponents(GuiComponent[] components) {
        sharedGuiComponents = components;
    }
}

