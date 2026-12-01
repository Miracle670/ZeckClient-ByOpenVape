package gg.zeck.module.none;

import com.google.common.collect.ImmutableList;
import gg.zeck.Zeck;
import gg.zeck.input.BindSet;
import gg.zeck.module.Mod;
import gg.zeck.unmap.ModBendable;
import java.util.Collections;
import java.util.List;

public class ClientSettingsGuiBindBendable
extends ModBendable {

    public ClientSettingsGuiBindBendable(Mod mod) {
        super(mod);
    }

    @Override
    public boolean usesOwnKeybindStorage() {
        return false;
    }

    @Override
    public boolean supportsActivationMode() {
        return false;
    }

    @Override
    public List<Integer> getBoundInputs() {
        return ImmutableList.copyOf(((BindSet)Zeck.INSTANCE.getPublicProfileSettings().guiBind.getValue()).getBoundInputs());
    }

    @Override
    public void setBoundInputs(List<Integer> inputCodes) {
        ((BindSet)Zeck.INSTANCE.getPublicProfileSettings().guiBind.getValue()).setBoundInputs(inputCodes);
        if (!this.hasValidBinding()) {
            this.setBoundInputs(Collections.singletonList(161));
        }
    }
}

