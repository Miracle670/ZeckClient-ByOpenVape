package gg.zeck.module.blatant;

import gg.zeck.Zeck;
import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventStepHeightOverride;
import gg.zeck.event.impl.EventStepSnapshot;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.threads.ResetTimerThread;
import gg.zeck.wrapper.impl.CPacketPlayerPosition;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.Minecraft;
import java.awt.Color;

public class Step
extends Mod {
    private static final String NAME = "Step";


    @EventHandler
    public void onStepHeightOverride(EventStepHeightOverride eventStepHeightOverride) {
        EntityPlayerSP localPlayer = Minecraft.thePlayer();
        if (eventStepHeightOverride.getRealHeight() > 0.5 && eventStepHeightOverride.getStepHeight() > 0.0 && !localPlayer.movementInput().G() && localPlayer.u$src$Z$g120nz()) {
            Zeck.INSTANCE.getModManager().getMod(Speed.class).setStage(-4);
            if (eventStepHeightOverride.getRealHeight() >= 0.87) {
                double stepHeight = eventStepHeightOverride.getRealHeight();
                double firstOffset = stepHeight * 0.42;
                double secondOffset = stepHeight * 0.75;
                localPlayer.sendQueue().addToSendQueue(CPacketPlayerPosition.newInstance(localPlayer.z(), localPlayer.N() + firstOffset, localPlayer.h(), localPlayer.b$src$Z$fqlxe4()));
                localPlayer.sendQueue().addToSendQueue(CPacketPlayerPosition.newInstance(localPlayer.z(), localPlayer.N() + secondOffset, localPlayer.h(), localPlayer.b$src$Z$fqlxe4()));
            }
            Minecraft.getTimer().setTimerSpeed(0.45f);
            ResetTimerThread resetTimerThread = new ResetTimerThread(this);
            resetTimerThread.start();
        }
    }

    public Step() {
        super(NAME, new Color(42, 175, 224).getRGB(), Category.OTHER);
    }

    @Override
    public boolean isBlatantMod() {
        return true;
    }

    @EventHandler
    public void onStepSnapshot(EventStepSnapshot eventStepSnapshot) {
        EntityPlayerSP localPlayer = Minecraft.thePlayer();
        if (!localPlayer.movementInput().G() && localPlayer.u$src$Z$g120nz()) {
            eventStepSnapshot.setStepHeight(1.0);
        }
    }
}

