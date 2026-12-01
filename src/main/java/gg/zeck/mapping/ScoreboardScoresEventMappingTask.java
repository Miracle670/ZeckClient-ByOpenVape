package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventScoreboardScores;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

public class ScoreboardScoresEventMappingTask
extends JavassistMappingTask {
    private static final String SCORES_RETURN_EXPRESSION = "$event.getScores();";

    @Override
    public void transform() {
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(Zeck.INSTANCE.getMappings().scoreboard.listPlayerScoresMethod, EventScoreboardScores.class);
        eventInjectionSpec.setReturnExpression(SCORES_RETURN_EXPRESSION);
        this.registerEventInjection(eventInjectionSpec);
    }

    public ScoreboardScoresEventMappingTask() {
        super(MappedClasses.F6);
    }
}
