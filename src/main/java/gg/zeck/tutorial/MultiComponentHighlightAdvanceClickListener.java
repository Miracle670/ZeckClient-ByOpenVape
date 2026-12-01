package gg.zeck.tutorial;

import gg.zeck.Zeck;
import gg.zeck.tutorial.MultiComponentHighlightTutorialAction;
import gg.zeck.tutorial.TutorialPage;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import java.awt.Point;

class MultiComponentHighlightAdvanceClickListener
implements GuiMouseListener {
    final MultiComponentHighlightTutorialAction o;

    @Override
    public void I(Point point) {
    }


    MultiComponentHighlightAdvanceClickListener(MultiComponentHighlightTutorialAction multiComponentHighlightTutorialAction) {
        this.o = multiComponentHighlightTutorialAction;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        if (mouseClickButton != MouseClickButton.LEFT_CLICK) {
            return;
        }
        TutorialPage tutorialPage = this.o.getPage();
        if (tutorialPage.getCurrentAction() != null && tutorialPage.getCurrentAction().equals(this.o)) {
            Zeck.INSTANCE.getTutorialManager().getCurrentPage().advanceToNextAction();
        }
    }
}

