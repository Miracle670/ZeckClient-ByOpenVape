package gg.zeck.tutorial.selector;

import gg.zeck.tutorial.TutorialTargetSelector;
import gg.zeck.tutorial.page.TextGuiTutorialPage;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.click.frame.SettingsFrameHeaderComponent;
import java.util.ArrayList;
import java.util.Arrays;

public class SettingsFrameHeaderSecondaryButtonTargetSelector
extends TutorialTargetSelector<SettingsFrameHeaderComponent> {
    private final TextGuiTutorialPage tutorialPage;
    private SettingsFrameHeaderComponent selectedHeader;

    private boolean matchesHeader(SettingsFrameHeaderComponent settingsFrameHeaderComponent) {
        this.selectedHeader = settingsFrameHeaderComponent;
        return true;
    }

    @Override
    public boolean matches(SettingsFrameHeaderComponent settingsFrameHeaderComponent) {
        return this.matchesHeader(settingsFrameHeaderComponent);
    }

    @Override
    public ArrayList<GuiComponent> findTargets(GuiComponent guiComponent) {
        if (this.getTargetType().isInstance(guiComponent)) {
            ArrayList<GuiComponent> arrayList = super.findTargets(guiComponent);
            if (arrayList != null && this.selectedHeader != null && this.selectedHeader.equals(guiComponent)) {
                return new ArrayList<GuiComponent>(Arrays.asList(this.selectedHeader.x$src$Lgg_zeck_ui_click_component_IconButtonComponent_$x1h5th()));
            }
            return arrayList;
        }
        return null;
    }


    public SettingsFrameHeaderSecondaryButtonTargetSelector(TextGuiTutorialPage textGuiTutorialPage, Class clazz) {
        super(clazz);
        this.tutorialPage = textGuiTutorialPage;
        this.selectedHeader = null;
    }
}
