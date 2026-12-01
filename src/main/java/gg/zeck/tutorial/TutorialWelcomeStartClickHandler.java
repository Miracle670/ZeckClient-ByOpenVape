package gg.zeck.tutorial;

import gg.zeck.Zeck;
import gg.zeck.tutorial.TutorialWelcomePanel;
import gg.zeck.ui.click.component.GuiClickListener;

class TutorialWelcomeStartClickHandler
implements GuiClickListener {
    final TutorialWelcomePanel F;

    TutorialWelcomeStartClickHandler(TutorialWelcomePanel tutorialWelcomePanel) {
        this.F = tutorialWelcomePanel;
    }

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.getTutorialManager().startTutorial();
    }
}
