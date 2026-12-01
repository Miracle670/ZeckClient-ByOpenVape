package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendCard;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import java.awt.Point;

class OnlineFriendCardToggleDetailsMouseListener
implements GuiMouseListener {
    private final OnlineFriendCard card;

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        OnlineFriendCard.handleCardClick(this.card, mouseClickButton);
    }

    OnlineFriendCardToggleDetailsMouseListener(OnlineFriendCard onlineFriendCard) {
        this.card = onlineFriendCard;
    }
}
