package gg.zeck.module.blatant;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPreEntityUpdate;
import gg.zeck.event.impl.EventPreMotion;
import gg.zeck.input.KeyboardInput;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.module.blatant.invwalk.InvWalkSettingsState;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.utils.MathUtil;
import gg.zeck.value.BooleanValue;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.GameSettings;
import gg.zeck.wrapper.impl.Minecraft;
import java.awt.Color;

public class InvWalk
extends Mod {
    private boolean bindsHeld;
    private final BooleanValue rotate;
    private final BooleanValue sneak;
    private final BooleanValue inventoryOnly = BooleanValue.create(this, "Inventory Only", false, "Only moves you when in inventory/pause screen.\nIgnores any chests/containers.");

    public InvWalk() {
        super("InvWalk", new Color(193, 113, 0).getRGB(), Category.OTHER, "Walk and look around in UI's\nUse arrow keys to look around\nDoes not bypass some anti-cheats!");
        this.sneak = BooleanValue.create(this, "Sneak", false, "Takes sneaking input");
        this.rotate = BooleanValue.create(this, "Rotate", false, "Rotates your head with the arrow keys.");
        this.setDefaultVisibility(false);
        this.addValue(this.inventoryOnly);
        this.addValue(this.sneak);
        this.addValue(this.rotate);
    }

    @EventHandler
    public void onPreEntityUpdate(EventPreEntityUpdate eventPreEntityUpdate) {
        if (eventPreEntityUpdate.getEntity().isInstance(MappedClasses.z5)) {
            if (this.shouldHandleCurrentScreen()) {
                this.bindsHeld = true;
                GameSettings gameSettings = Minecraft.gameSettings();
                InvWalkSettingsState.synchronizeKey(gameSettings.Y());
                InvWalkSettingsState.synchronizeKey(gameSettings.s());
                InvWalkSettingsState.synchronizeKey(gameSettings.x$src$Lgg_zeck_wrapper_impl_KeyBinding_$1cf7isg());
                InvWalkSettingsState.synchronizeKey(gameSettings.g$src$Lgg_zeck_wrapper_impl_KeyBinding_$qqn5n3());
                InvWalkSettingsState.synchronizeKey(gameSettings.O());
                if (this.sneak.getEffectiveValue().booleanValue()) {
                    InvWalkSettingsState.synchronizeKey(gameSettings.d$src$Lgg_zeck_wrapper_impl_KeyBinding_$adn2z0());
                }
            } else {
                if (this.bindsHeld) {
                    this.resetBinds();
                }
                this.bindsHeld = false;
            }
        }
    }

    public boolean shouldHandleCurrentScreen() {
        if (Minecraft.currentScreen().isNull()) {
            return false;
        }
        if (ClientSettings.activeComponent != null) {
            return false;
        }
        if (!(Minecraft.currentScreen().isInstance(MappedClasses.Ft) && Minecraft.currentScreen().isInstance(MappedClasses.YS) || !this.inventoryOnly.getEffectiveValue().booleanValue())) {
            return false;
        }
        return !Minecraft.currentScreen().isInstance(MappedClasses.qo);
    }

    @Override
    public boolean isBlatantMod() {
        return false;
    }

    private void resetBinds() {
        GameSettings gameSettings = Minecraft.gameSettings();
        InvWalkSettingsState.synchronizeKey(gameSettings.Y());
        InvWalkSettingsState.synchronizeKey(gameSettings.s());
        InvWalkSettingsState.synchronizeKey(gameSettings.x$src$Lgg_zeck_wrapper_impl_KeyBinding_$1cf7isg());
        InvWalkSettingsState.synchronizeKey(gameSettings.g$src$Lgg_zeck_wrapper_impl_KeyBinding_$qqn5n3());
        InvWalkSettingsState.synchronizeKey(gameSettings.O());
        InvWalkSettingsState.synchronizeKey(gameSettings.d$src$Lgg_zeck_wrapper_impl_KeyBinding_$adn2z0());
    }

    @Override
    public void onDisable() {
        if (Minecraft.currentScreen().isNotNull()) {
            GameSettings gameSettings = Minecraft.gameSettings();
            InvWalkSettingsState.setPressed(gameSettings.Y(), false);
            InvWalkSettingsState.setPressed(gameSettings.s(), false);
            InvWalkSettingsState.setPressed(gameSettings.x$src$Lgg_zeck_wrapper_impl_KeyBinding_$1cf7isg(), false);
            InvWalkSettingsState.setPressed(gameSettings.g$src$Lgg_zeck_wrapper_impl_KeyBinding_$qqn5n3(), false);
            InvWalkSettingsState.setPressed(gameSettings.O(), false);
            InvWalkSettingsState.setPressed(gameSettings.d$src$Lgg_zeck_wrapper_impl_KeyBinding_$adn2z0(), false);
        } else {
            this.resetBinds();
        }
    }

    @EventHandler
    public void onMotionUpdate(EventPreMotion eventPreMotion) {
        if (this.rotate.getEffectiveValue().booleanValue()) {
            EntityPlayerSP player = Minecraft.thePlayer();
            if (this.shouldHandleCurrentScreen()) {
                if (KeyboardInput.isKeyDown(38) && player.V() - 3.0f > -90.0f) {
                    player.C(MathUtil.clamp(player.V() - 3.0f, -89.5f, 89.5f));
                }
                if (KeyboardInput.isKeyDown(40) && player.V() + 3.0f < 90.0f) {
                    player.C(MathUtil.clamp(player.V() + 3.0f, -89.5f, 89.5f));
                }
                if (KeyboardInput.isKeyDown(37)) {
                    player.H(player.J() - 5.0f);
                }
                if (KeyboardInput.isKeyDown(39)) {
                    player.H(player.J() + 5.0f);
                }
            }
        }
    }

}

