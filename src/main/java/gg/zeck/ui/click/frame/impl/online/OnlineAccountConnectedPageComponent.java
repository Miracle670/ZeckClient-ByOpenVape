package gg.zeck.ui.click.frame.impl.online;

import gg.zeck.Zeck;
import gg.zeck.account.AccountInfo;
import gg.zeck.manager.client.OnlineConnectionManager;
import gg.zeck.ui.click.component.PanelComponent;
import gg.zeck.ui.click.component.SimpleTextLabelComponent;
import gg.zeck.ui.click.component.SpacerComponent;
import gg.zeck.ui.click.component.WrappingTextLabelComponent;
import gg.zeck.ui.click.component.gui.TextButton;
import gg.zeck.ui.click.component.layout.PaddedComponent;
import gg.zeck.ui.click.frame.impl.online.OnlineConnectionSettingsPageComponent;
import gg.zeck.ui.click.frame.impl.profile.PublicProfileUserAvatarComponent;
import java.awt.Color;

public class OnlineAccountConnectedPageComponent
extends OnlineConnectionSettingsPageComponent {
    private final SimpleTextLabelComponent Gj;
    private TextButton Ge = new TextButton("Login", Color.RED);
    private PanelComponent Gc = new PanelComponent(104.0, 65.0);
    private PanelComponent Gz = new PanelComponent(104.0, 20.0);
    private PublicProfileUserAvatarComponent Gm;

    @Override
    public void s() {
        this.Gm.W(currentUserId());
    }

    private static String currentUsername() {
        AccountInfo accountInfo = Zeck.INSTANCE == null ? null : Zeck.INSTANCE.getAccountInfo();
        return accountInfo == null || accountInfo.getUsername() == null ? "User" : accountInfo.getUsername();
    }

    private static long currentUserId() {
        AccountInfo accountInfo = Zeck.INSTANCE == null ? null : Zeck.INSTANCE.getAccountInfo();
        return accountInfo == null ? -1L : accountInfo.getUserId();
    }

    public OnlineAccountConnectedPageComponent() {
        this.l$src$Lgg_zeck_ui_click_layout_ComponentLayout_$di1tij().M("wrap");
        this.Gc.setShowDisabledOverlay(false);
        this.Gc.l$src$Lgg_zeck_ui_click_layout_ComponentLayout_$di1tij().M("wrap");
        this.Gm = new PublicProfileUserAvatarComponent(null, 16.0, 16.0);
        this.Gm.setShowBorder(true);
        this.Gj = new WrappingTextLabelComponent("Welcome back,\n" + currentUsername(), 1.0, OnlineAccountConnectedPageComponent.J.A);
        this.Gj.o(104.0);
        this.Gj.Y(12.0);
        this.Gj.setBold(true);
        this.Gc.h(new PaddedComponent(6.0, 6.0, this.A() / 2.0 - this.Gm.A() / 2.0, 0.0, this.Gm), new Object[0]);
        this.Gc.h(new PaddedComponent(2.0, 0.0, this.Gj), new Object[0]);
        this.Gc.h(new SpacerComponent(0.0, 4.0), new Object[0]);
        this.Gz.setShowDisabledOverlay(false);
        this.Ge = new TextButton("Login", OnlineAccountConnectedPageComponent.J.B, OnlineAccountConnectedPageComponent.J.O);
        this.Ge.o(50.0);
        this.Ge.Y(14.0);
        this.Ge.setDeriveTextColorFromBackground(false);
        this.Ge.setNormalTextColor(OnlineAccountConnectedPageComponent.J.A);
        this.Ge.setUseAlternateFont(true);
        this.Gz.h(new SpacerComponent(27.0, 0.0), new Object[0]);
        this.Gz.h(this.Ge, new Object[0]);
        this.addChildren(new SpacerComponent(0.0, 10.0), this.Gc, this.Gz);
        this.Ge.addClickListener(OnlineConnectionManager.INSTANCE::connect);
    }
}
