package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MScore;
import gg.zeck.wrapper.Wrapper;

public class Score
extends Wrapper {
    public Score(Object object) {
        super(object);
    }

    public String getOwner() {
        return MScore.getOwner(Score.zeckInstance.getMappingsMapperCompat().score, this.I);
    }

    public int getScore() {
        return MScore.getScore(Score.zeckInstance.getMappingsMapperCompat().score, this.I);
    }
}
