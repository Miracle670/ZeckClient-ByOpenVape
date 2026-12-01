package gg.zeck.ui.click.frame.impl.profile;

import gg.zeck.Zeck;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;
import java.util.ArrayList;
import java.util.List;

public class ProfilesSettingsFrameState {
    public static List<GuiComponent> F(boolean bl) {
        ArrayList<GuiComponent> arrayList = new ArrayList<GuiComponent>();
        arrayList.add(new BooleanToggleComponent(Zeck.INSTANCE.getPublicProfileSettings().autoLoadModuleStates));
        if (!bl) {
            arrayList.add(new BooleanToggleComponent(Zeck.INSTANCE.getPublicProfileSettings().framePositionsPerProfile));
        }
        return arrayList;
    }

}

