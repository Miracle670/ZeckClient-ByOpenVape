package gg.zeck.input;

import gg.zeck.event.impl.EventTickBase;
import gg.zeck.event.impl.SyntheticAttackRequestEvent;
import gg.zeck.input.KeyBindingHelper;
import gg.zeck.module.Mod;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.KeyBinding;
import gg.zeck.wrapper.impl.Minecraft;

public class AttackKeyController {
    public static void releaseAttackKey() {
        if (AttackKeyController.shouldRunOnClientTick()) {
            EventTickBase.PRE_TICK_EXECUTOR.execute(AttackKeyController::releaseAttackKeyNow);
            return;
        }
        AttackKeyController.releaseAttackKeyNow();
    }

    private static void releaseAttackKeyNow() {
        KeyBinding attackKey = Minecraft.a_w3_0_S().F();
        KeyBindingHelper.updateKeyBinding(attackKey, false, false);
    }

    public static boolean requestSyntheticAttack(Mod module) {
        if (AttackKeyController.shouldRunOnClientTick()) {
            EventTickBase.PRE_TICK_EXECUTOR.execute(() -> AttackKeyController.requestSyntheticAttackNow(module));
            return true;
        }
        return AttackKeyController.requestSyntheticAttackNow(module);
    }

    private static boolean requestSyntheticAttackNow(Mod module) {
        SyntheticAttackRequestEvent event = new SyntheticAttackRequestEvent(module);
        if (event.fire()) {
            return false;
        }
        AttackKeyController.pressAttackKeyNow();
        return true;
    }

    public static void pressAttackKey() {
        if (AttackKeyController.shouldRunOnClientTick()) {
            EventTickBase.PRE_TICK_EXECUTOR.execute(AttackKeyController::pressAttackKeyNow);
            return;
        }
        AttackKeyController.pressAttackKeyNow();
    }

    private static void pressAttackKeyNow() {
        KeyBindingHelper.updateKeyBinding(Minecraft.a_w3_0_S().F(), true, true);
    }

    private static boolean shouldRunOnClientTick() {
        if (!ForgeVersion.MC_26_2.d()) {
            return false;
        }
        Thread ownerThread = EventTickBase.PRE_TICK_EXECUTOR.getOwnerThread();
        return ownerThread == null || !Thread.currentThread().equals(ownerThread);
    }
}
