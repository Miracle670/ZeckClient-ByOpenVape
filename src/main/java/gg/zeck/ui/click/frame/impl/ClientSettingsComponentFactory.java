package gg.zeck.ui.click.frame.impl;

import com.google.gson.JsonObject;
import gg.zeck.Zeck;
import gg.zeck.api.ApiResponse;
import gg.zeck.api.ApiServices;
import gg.zeck.config.PublicProfileSettings;
import gg.zeck.manager.client.OnlineConnectionManager;
import gg.zeck.manager.client.OnlineConnectionState;
import gg.zeck.mapping.ItemMappingEntry;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.notification.NotificationText;
import gg.zeck.protocol.ZeusConnectionManager;
import gg.zeck.protocol.packet.GroupCreateResponsePacket;
import gg.zeck.protocol.packet.GroupCreateStatus;
import gg.zeck.ui.click.component.ColorDividerComponent;
import gg.zeck.ui.click.component.DropdownSelectComponent;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.click.component.input.BindValueRowComponent;
import gg.zeck.ui.click.component.module.ModuleComponent;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;
import gg.zeck.ui.click.component.value.ClientSettingsColorValueEditorComponent;
import gg.zeck.ui.click.component.value.ClientSettingsEntityCheckDependentToggleComponent;
import gg.zeck.ui.click.component.value.ClientSettingsPrimaryBooleanToggle;
import gg.zeck.ui.click.component.value.ClientSettingsSecondaryBooleanToggle;
import gg.zeck.ui.click.component.value.ClientSettingsTertiaryBooleanToggle;
import gg.zeck.ui.click.component.value.ClientSettingsThemeBooleanToggle;
import gg.zeck.ui.click.component.value.NumberSliderComponent;
import gg.zeck.ui.click.component.value.PublicProfileModeDropdownComponent;
import gg.zeck.ui.click.frame.Frame;
import gg.zeck.ui.click.text.SuffixTextTruncationIndexCache;
import gg.zeck.ui.click.text.TextTruncationIndexCache;
import gg.zeck.ui.font.FontManager;
import gg.zeck.ui.font.SmoothFontRenderer;
import gg.zeck.ui.theme.ThemeColors;
import gg.zeck.utils.render.ItemIconRenderer;
import gg.zeck.wrapper.Wrapper;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.I18n;
import gg.zeck.wrapper.impl.Item;
import gg.zeck.wrapper.impl.ItemStack;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.Potion;
import gg.zeck.wrapper.impl.StatusEffect;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ClientSettingsComponentFactory {
    private static void lambda$createSubmenuComponents$14() {
        for (int i = 0; i < 45; ++i) {
            ItemStack itemStack = Minecraft.thePlayer().V$src$Lgg_zeck_wrapper_impl_InventoryPlayer_$erqak6().c(i);
            if (itemStack.isNull()) continue;
            Zeck.debugLog("Display Name: " + itemStack.x() + " ID: " + Item.f(itemStack.getItem()) + " Slot: " + i);
        }
    }

    private static void lambda$createMainChildren$9() {
        Zeck.debugLog("Saving settings...");
        JsonObject jsonObject = Zeck.INSTANCE.getSyncThread().buildSettingsPayload(true);
        ApiServices.getInstance().getUserDataApi().saveUserData(jsonObject).thenAccept(ClientSettingsComponentFactory::lambda$null$7).exceptionally(ClientSettingsComponentFactory::lambda$null$8);
    }

    private static GuiComponent[] W(ClientSettings clientSettings, boolean bl) {
        ArrayList<GuiComponent> arrayList = new ArrayList<GuiComponent>();
        arrayList.add(new BooleanToggleComponent(clientSettings.blurBackground));
        arrayList.add(new BooleanToggleComponent(clientSettings.guiBindIndicator));
        arrayList.add(new BooleanToggleComponent(clientSettings.showTooltips));
        if (!bl) {
            arrayList.add(new BooleanToggleComponent(clientSettings.showLegitMode));
        }
        arrayList.add(new NumberSliderComponent(clientSettings.rainbowSpeed));
        arrayList.add(new DropdownSelectComponent(Zeck.INSTANCE.getPublicProfileSettings().guiStyle));
        if (bl) {
            arrayList.add(new BooleanToggleComponent(clientSettings.showEnabledCount));
        }
        arrayList.add(new DropdownSelectComponent(Zeck.INSTANCE.getClientSettings().guiScale));
        if (!bl) {
            arrayList.add(new DropdownSelectComponent(ClientSettings.INSTANCE.searchBarStyle));
        }
        return arrayList.toArray(new GuiComponent[0]);
    }

    private static Void lambda$null$8(Throwable throwable) {
        Zeck.logThrowable(throwable);
        return null;
    }

    private static Void lambda$null$5(Throwable throwable) {
        Zeck.logThrowable(throwable);
        return null;
    }

    public static List<GuiComponent> M(ThemeColors themeColors, gg.zeck.config.ClientSettings clientSettings, ClientSettings clientSettings2, boolean bl) {
        ArrayList<GuiComponent> arrayList = new ArrayList<GuiComponent>();
        ClientSettingsColorValueEditorComponent clientSettingsColorValueEditorComponent = new ClientSettingsColorValueEditorComponent(clientSettings.guiColor);
        arrayList.add(clientSettingsColorValueEditorComponent);
        arrayList.add(new BindValueRowComponent("Rebind GUI", clientSettings2.getBind()).w("Change the bind of the GUI"));
        arrayList.add(new ColorDividerComponent(themeColors.i));
        return arrayList;
    }

    private static void lambda$createSubmenuComponents$13() {
        Zeck.INSTANCE.getProfilesManager().resetAllSettings();
    }

    private static void lambda$createSubmenuComponents$16() {
        int n = 0;
        Zeck.debugLog("Potion Data Dump Version: " + ForgeVersion.c());
        Zeck.debugLog("__________________________________________________________");
        while (true) {
            Wrapper wrapper;
            if (ForgeVersion.MC_1_16_5.d()) {
                wrapper = StatusEffect.E(n);
                if (wrapper.isNull()) {
                    if (n != 0) break;
                    ++n;
                    continue;
                }
                Zeck.debugLog(n + " -> Display Name: " + ((StatusEffect)wrapper).d());
            } else {
                wrapper = Potion.getPotionById(n);
                if (wrapper.isNull()) {
                    if (n != 0) break;
                    ++n;
                    continue;
                }
                Zeck.debugLog(n + " -> Translation Key: " + ((Potion)wrapper).y$src$Ljava_lang_String_$yl6pfj() + " Display Name: " + I18n.format(((Potion)wrapper).y$src$Ljava_lang_String_$yl6pfj(), new Object[0]));
            }
            ++n;
        }
        Zeck.debugLog("__________________________________________________________");
    }

    private static void lambda$createSubmenuComponents$17() {
        Zeck.INSTANCE.getFontManager().U();
    }

    private static void lambda$createMainChildren$1() {
        try {
            ItemIconRenderer.clear();
        }
        catch (Exception exception) {
            // empty catch block
        }
        Zeck.INSTANCE.getNotificationManager().showInfo("Cleared", "Cleared ItemStack Cache", 3000L);
    }

    private static void lambda$createMainChildren$12() {
        if (OnlineConnectionManager.INSTANCE.getConnectionState() != OnlineConnectionState.ONLINE) {
            Zeck.INSTANCE.getNotificationManager().showInfo("Zeck Online", "You must be logged in to perform this action!", 3000L);
            return;
        }
        ZeusConnectionManager.T().u().w(ClientSettingsComponentFactory::lambda$null$10, ClientSettingsComponentFactory::lambda$null$11);
    }

    private static void lambda$createMainChildren$6() {
        ApiServices.getInstance().getUserDataApi().getUserData().thenAccept(ClientSettingsComponentFactory::lambda$null$4).exceptionally(ClientSettingsComponentFactory::lambda$null$5);
    }

    private static void lambda$null$11() {
    }

    private static void lambda$null$10(GroupCreateResponsePacket groupCreateResponsePacket) {
        if (groupCreateResponsePacket.getStatus() == GroupCreateStatus.SUCCESS) {
            Zeck.INSTANCE.getNotificationManager().showInfo("Zeck Online", "Party created", 3000L);
        } else {
            Zeck.INSTANCE.getNotificationManager().showInfo("Zeck Online", NotificationText.localize("Party creation error: ") + (Object)((Object)groupCreateResponsePacket.getStatus()), 3000L);
        }
    }

    private static void lambda$createMainChildren$3() {
        Zeck.debugLog("Reloading settings...");
        Zeck.INSTANCE.getSyncThread().loadConfig();
    }

    private static void lambda$createMainChildren$2() {
        ItemMappingEntry itemMappingEntry = Zeck.INSTANCE.getItemStackResolver().resolve(Minecraft.thePlayer().B$src$Lgg_zeck_wrapper_impl_ItemStack_$impdvt());
        Zeck.INSTANCE.getNotificationManager().showInfo("Universal Item", NotificationText.localize("You're holding: ") + (itemMappingEntry != null ? itemMappingEntry.getResourceKey() : null), 3000L);
    }

    private static void lambda$createSubmenuComponents$15() {
        for (Frame frame : ClientSettings.getAllFrames()) {
            if (!(frame instanceof ModuleCategoryFrame)) continue;
            ModuleCategoryFrame moduleCategoryFrame = (ModuleCategoryFrame)frame;
            moduleCategoryFrame.setVisible(true);
            for (GuiComponent guiComponent : moduleCategoryFrame.f()) {
                if (!(guiComponent instanceof ModuleComponent)) continue;
                ModuleComponent moduleComponent = (ModuleComponent)guiComponent;
                moduleComponent.expandValueComponents();
            }
        }
        ClientSettings.clearPositionedFrames();
    }

    private static void lambda$null$4(ApiResponse apiResponse) {
        Zeck.debugLog("response = " + apiResponse);
    }


    private ClientSettingsComponentFactory() {
    }

    public static Map<ThemeComponentGroupKey, GuiComponent[]> d(ThemeColors themeColors, gg.zeck.config.ClientSettings clientSettings, ClientSettings clientSettings2, boolean bl) {
        PublicProfileSettings publicProfileSettings = Zeck.INSTANCE.getPublicProfileSettings();
        LinkedHashMap<ThemeComponentGroupKey, GuiComponent[]> linkedHashMap = new LinkedHashMap<ThemeComponentGroupKey, GuiComponent[]>();
        linkedHashMap.put(new ThemeComponentGroupKey("General", null), new GuiComponent[]{new BooleanToggleComponent(clientSettings2.multiKeybinding), new BooleanToggleComponent(publicProfileSettings.autoSave), new BooleanToggleComponent(OnlineConnectionManager.INSTANCE.getGlobalSettingsController().getCacheData()), new PublicProfileModeDropdownComponent(publicProfileSettings.language), new ClientSettingsActionButtonRowComponent("Reset current profile", ClientSettingsComponentFactory::lambda$createSubmenuComponents$13).w("This will set your current profile to the default settings of Zeck")});
        linkedHashMap.put(new ThemeComponentGroupKey("Modules", null), new GuiComponent[]{new ColorDividerComponent(themeColors.l), new BooleanToggleComponent(clientSettings.lobbyCheck), new BooleanToggleComponent(clientSettings.sanityCheck), new BooleanToggleComponent(clientSettings.showNbtTags), new BooleanToggleComponent(clientSettings.healthPrediction), new BooleanToggleComponent(clientSettings.disableFreecamOnInject), new ClientSettingsEntityCheckDependentToggleComponent(clientSettings.estimateFoodHealing, clientSettings), new ClientSettingsThemeBooleanToggle(clientSettings.estimateFallDamage, clientSettings)});
        linkedHashMap.put(new ThemeComponentGroupKey("Silent Aim", null), new GuiComponent[]{new DropdownSelectComponent(clientSettings.movementCorrection), new BooleanToggleComponent(clientSettings.thirdPersonAimView), new BooleanToggleComponent(clientSettings.aimIndicator), new BooleanToggleComponent(clientSettings.useReach), new BooleanToggleComponent(clientSettings.useHitboxes)});
        linkedHashMap.put(new ThemeComponentGroupKey("GUI", "newgui"), ClientSettingsComponentFactory.W(clientSettings2, bl));
        linkedHashMap.put(new ThemeComponentGroupKey("Sound", null), new GuiComponent[]{new NumberSliderComponent(publicProfileSettings.volume), new BooleanToggleComponent(publicProfileSettings.muted)});
        linkedHashMap.put(new ThemeComponentGroupKey("Notifications", null), new GuiComponent[]{new BooleanToggleComponent(publicProfileSettings.notifications), new ClientSettingsPrimaryBooleanToggle(publicProfileSettings.toggleAlerts, publicProfileSettings), new ClientSettingsTertiaryBooleanToggle(publicProfileSettings.profileSwitchNotifications, publicProfileSettings), new ClientSettingsSecondaryBooleanToggle(publicProfileSettings.friendNotifications, publicProfileSettings)});
        return linkedHashMap;
    }

    private static void lambda$createMainChildren$0() {
        Zeck.INSTANCE.getNotificationManager().showInfo("Test header", "test body", 500000L);
    }

    private static void lambda$null$7(ApiResponse apiResponse) {
        Zeck.debugLog("response = " + apiResponse);
    }

    private static void x() {
        Zeck.debugLog("=== Cache Sizes ===");
        Zeck.debugLog("CutoffLabelManager: " + SuffixTextTruncationIndexCache.INSTANCE.getCacheSize());
        Zeck.debugLog("SmoothCutoffLabelManager: " + TextTruncationIndexCache.INSTANCE.getCacheSize());
        Zeck.debugLog("--- FontRenderers ---");
        FontManager fontManager = Zeck.INSTANCE.getFontManager();
        Map<String, Map<Integer, SmoothFontRenderer>> map = fontManager.n();
        for (Map.Entry<String, Map<Integer, SmoothFontRenderer>> entry : map.entrySet()) {
            String string = entry.getKey();
            Map<Integer, SmoothFontRenderer> map2 = entry.getValue();
            for (Map.Entry<Integer, SmoothFontRenderer> entry2 : map2.entrySet()) {
                int n = entry2.getKey();
                SmoothFontRenderer smoothFontRenderer = entry2.getValue();
                Zeck.debugLog(string + "[" + n + "] cachedWidths=" + smoothFontRenderer.b() + " cachedStripped=" + smoothFontRenderer.R());
            }
        }
        Zeck.debugLog("===================");
    }
}
