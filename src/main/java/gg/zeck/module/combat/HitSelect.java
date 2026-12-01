package gg.zeck.module.combat;

import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.module.combat.wtap.WTapRightClickUseCancelMode;
import gg.zeck.module.combat.wtap.WTapSprintResetMode;
import gg.zeck.unmap.ModeSelection;
import gg.zeck.value.ModeValue;
import gg.zeck.value.NumberValue;
import gg.zeck.value.SubModuleValue;

public class HitSelect
extends Mod {
    private final SubModuleValue<WTapRightClickUseCancelMode> rightClickUseCancel = new WTapRightClickUseCancelMode(this, "Right-click use cancel").getSelectionValue();
    private final NumberValue chance;
    private final SubModuleValue<WTapSprintResetMode> sprintReset = new WTapSprintResetMode(this, "Normal").getSelectionValue();
    private final ModeValue mode = ModeValue.create((Object)this, "Mode", this.rightClickUseCancel, this.rightClickUseCancel, this.sprintReset);

    @Override
    public String getDetailedSuffix() {
        return this.getSimpleSuffix() + " " + this.chance.getDisplayValue() + "%";
    }


    public HitSelect() {
        super("HitSelect", 82881230, Category.COMBAT, "");
        this.chance = NumberValue.create(this, "Chance", "#", "%", 0.0, 90.0, 100.0);
        this.addValue(this.mode, this.chance);
        this.mode.setDescription("Mode");
        this.chance.setMaximumFractionDigits(0);
    }

    public boolean shouldTrigger() {
        return (Double)this.chance.java_lang_Object_K() >= Math.random() * 100.0;
    }

    public boolean isRightClickCancelActive() {
        if (!this.rightClickUseCancel.isSelected()) {
            return false;
        }
        return this.rightClickUseCancel.getInstance().isCancelActive();
    }

    @Override
    public String getSimpleSuffix() {
        return ((ModeSelection)this.mode.java_lang_Object_K()).getName();
    }
}
