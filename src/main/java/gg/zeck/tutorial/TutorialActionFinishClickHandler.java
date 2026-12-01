package gg.zeck.tutorial;

import gg.zeck.Zeck;
import gg.zeck.tutorial.TutorialPage;
import gg.zeck.ui.click.component.GuiClickListener;

class TutorialActionFinishClickHandler
implements GuiClickListener {
    final TutorialPage w;

    TutorialActionFinishClickHandler(TutorialPage tutorialPage) {
        this.w = tutorialPage;
    }

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.getTutorialManager().completeCurrentPage();
    }
}
