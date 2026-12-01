package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.module.render.hud.ScoreboardHudModule;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.ScoreObjective;

public class EventScoreboardObjectiveRender
extends Event {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }


    public EventScoreboardObjectiveRender(Object objectiveOrMatrixStackHandle, Object objectiveOrRenderContextHandle) {
        ScoreboardHudModule scoreboardHudModule = Zeck.INSTANCE.getModManager().getMod(ScoreboardHudModule.class);
        if (ForgeVersion.MC_1_16_5.d()) {
            scoreboardHudModule.updateObjective(new ScoreObjective(objectiveOrRenderContextHandle));
        } else {
            scoreboardHudModule.updateObjective(new ScoreObjective(objectiveOrMatrixStackHandle));
        }
    }

    public EventScoreboardObjectiveRender(Object objectiveHandle, int x, int y, Object scoreboardHandle) {
        ScoreboardHudModule scoreboardHudModule = Zeck.INSTANCE.getModManager().getMod(ScoreboardHudModule.class);
        scoreboardHudModule.updateObjective(new ScoreObjective(objectiveHandle));
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public boolean fire() {
        ScoreboardHudModule scoreboardHudModule = Zeck.INSTANCE.getModManager().getMod(ScoreboardHudModule.class);
        this.setCancelled(scoreboardHudModule.boolean_r());
        return super.fire();
    }
}

