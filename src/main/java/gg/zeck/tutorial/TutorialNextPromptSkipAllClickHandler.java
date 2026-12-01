package gg.zeck.tutorial;

import gg.zeck.Zeck;
import gg.zeck.tutorial.TutorialNextPromptPanel;
import gg.zeck.tutorial.TutorialState;
import gg.zeck.ui.click.component.GuiClickListener;

public class TutorialNextPromptSkipAllClickHandler
implements GuiClickListener {
    final TutorialNextPromptPanel T;

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.getTutorialManager().setState(TutorialState.COMPLETED_ALL);
    }

    public TutorialNextPromptSkipAllClickHandler(TutorialNextPromptPanel tutorialNextPromptPanel) {
        this.T = tutorialNextPromptPanel;
    }
}
