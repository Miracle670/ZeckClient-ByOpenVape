package gg.zeck.module.render.hud;

import com.google.common.base.Predicate;
import gg.zeck.module.render.hud.ScoreboardHudModule;
import gg.zeck.wrapper.impl.Score;

class ScoreboardVisibleScorePredicate
implements Predicate<Score> {
    @Override
    public boolean apply(Score score) {
        return score.getOwner() != null && !score.getOwner().startsWith("#");
    }

    ScoreboardVisibleScorePredicate() {
    }
}
