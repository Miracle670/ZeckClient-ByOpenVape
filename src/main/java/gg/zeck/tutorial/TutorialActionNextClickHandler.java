package gg.zeck.tutorial;

import gg.zeck.tutorial.TutorialPage;
import gg.zeck.ui.click.component.GuiClickListener;

class TutorialActionNextClickHandler
implements GuiClickListener {
    final TutorialPage o;

    @Override
    public void onPrimaryClick() {
        this.o.advanceToNextAction();
    }

    TutorialActionNextClickHandler(TutorialPage bF) {
        this.o = bF;
    }
}
