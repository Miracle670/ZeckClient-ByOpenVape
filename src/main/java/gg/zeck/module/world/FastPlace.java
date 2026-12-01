package gg.zeck.module.world;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.module.control.SharedModuleControlClaims;
import gg.zeck.unmap.ModeOption;
import gg.zeck.unmap.ModeSelection;
import gg.zeck.utils.ItemStackScoreUtil;
import gg.zeck.value.ModeValue;
import gg.zeck.value.NumberValue;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.EnumHand;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.ItemStack;
import gg.zeck.wrapper.impl.Minecraft;

public class FastPlace
extends Mod {
    private final ModeOption projectilesOption;
    private final ModeValue heldItemMode;
    private final ModeOption allOption;
    private static final long MODULE_COLOR = 506362964711178016L;
    private final NumberValue delayValue = NumberValue.create((Object)this, "Delay", "#", "", 0.0, 1.0, 4.0, 1.0);
    private final ModeOption blocksOption;

    public FastPlace() {
        super("FastPlace", (int)MODULE_COLOR, Category.WORLD, "Changes the block place delay.");
        this.allOption = new ModeOption("All");
        this.blocksOption = new ModeOption("Blocks");
        this.projectilesOption = new ModeOption("Projectiles");
        this.heldItemMode = ModeValue.create((Object)this, "Held Item", "What kind of items should FastPlace function with?\nAll - All items/blocks\nBlocks - All blocks\nProjectiles - Snowballs & Eggs", (ModeSelection)this.allOption, this.allOption, this.blocksOption, this.projectilesOption);
        this.addValue(this.heldItemMode, this.delayValue);
    }

    @EventHandler
    public void onTick(EventPreTick eventPreTick) {
        EntityPlayerSP entityPlayerSP = Minecraft.thePlayer();
        if (entityPlayerSP.isNull()) {
            return;
        }
        if (SharedModuleControlClaims.rightClickUse.isClaimed()) {
            return;
        }
        ItemStack mainHandStack = entityPlayerSP.getHeldItemHand();
        ItemStack offHandStack = ForgeVersion.MC_1_12_2.d() ? entityPlayerSP.i(EnumHand.offHand()) : new ItemStack(null);
        if (this.heldItemMode.getValue() == this.blocksOption && !this.isBlock(mainHandStack) && !this.isBlock(offHandStack)) {
            return;
        }
        if (this.heldItemMode.getValue() == this.projectilesOption && !this.isProjectile(mainHandStack) && !this.isProjectile(offHandStack)) {
            return;
        }
        if ((double)Minecraft.w() > (Double)this.delayValue.getValue()) {
            Minecraft.E(((Double)this.delayValue.getValue()).intValue());
        }
    }

    private boolean isProjectile(ItemStack itemStack) {
        return itemStack.isNotNull() && itemStack.getItem().isNotNull() && ItemStackScoreUtil.Z(itemStack.getItem());
    }

    private boolean isBlock(ItemStack itemStack) {
        return itemStack.isNotNull() && itemStack.getItem().isNotNull() && itemStack.getItem().isInstance(MappedClasses.Vw);
    }

}

