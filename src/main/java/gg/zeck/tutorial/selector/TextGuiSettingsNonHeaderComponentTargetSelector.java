package gg.zeck.tutorial.selector;

import gg.zeck.tutorial.TutorialTargetSelector;
import gg.zeck.tutorial.page.TextGuiTutorialPage;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.click.frame.SettingsFrameHeaderComponent;

public class TextGuiSettingsNonHeaderComponentTargetSelector
extends TutorialTargetSelector<GuiComponent> {
    private final TextGuiTutorialPage tutorialPage;

    public TextGuiSettingsNonHeaderComponentTargetSelector(TextGuiTutorialPage textGuiTutorialPage, Class clazz) {
        super(clazz);
        this.tutorialPage = textGuiTutorialPage;
    }

    @Override
    public boolean matches(GuiComponent guiComponent) {
        boolean bl = !(guiComponent instanceof SettingsFrameHeaderComponent);
        return bl;
    }

}

