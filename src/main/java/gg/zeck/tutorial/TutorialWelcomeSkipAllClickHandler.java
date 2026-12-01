package gg.zeck.tutorial;

import gg.zeck.Zeck;
import gg.zeck.tutorial.TutorialState;
import gg.zeck.tutorial.TutorialWelcomePanel;
import gg.zeck.ui.click.component.GuiClickListener;

class TutorialWelcomeSkipAllClickHandler
implements GuiClickListener {
    final TutorialWelcomePanel F;

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.getTutorialManager().setState(TutorialState.COMPLETED_ALL);
    }

    TutorialWelcomeSkipAllClickHandler(TutorialWelcomePanel tutorialWelcomePanel) {
        this.F = tutorialWelcomePanel;
    }
}
