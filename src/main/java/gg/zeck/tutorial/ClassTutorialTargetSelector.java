package gg.zeck.tutorial;

import gg.zeck.tutorial.TutorialTargetSelector;
import gg.zeck.ui.click.component.GuiComponent;

class ClassTutorialTargetSelector
extends TutorialTargetSelector<GuiComponent> {
    private final Class selectedClass;

    @Override
    public boolean matches(GuiComponent guiComponent) {
        return this.selectedClass.isInstance(guiComponent);
    }

    ClassTutorialTargetSelector(Class clazz, Class clazz2) {
        super(clazz);
        this.selectedClass = clazz2;
    }
}
