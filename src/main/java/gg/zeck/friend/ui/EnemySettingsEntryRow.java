package gg.zeck.friend.ui;

import gg.zeck.friend.Enemy;
import gg.zeck.ui.click.GuiMouseEvent;
import gg.zeck.ui.click.component.SelectableTextRowComponent;

public class EnemySettingsEntryRow
extends SelectableTextRowComponent {
    private final Enemy enemy;

    @Override
    public boolean isSelected() {
        return !this.enemy.isExclusive();
    }

    public Enemy getEnemy() {
        return this.enemy;
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
        this.enemy.setExclusive(!this.enemy.isExclusive());
    }


    @Override
    public void H() {
        String text = this.enemy.getName();
        if (!this.enemy.getDisplayName().equals(this.enemy.getName()) && !this.isHovered()) {
            text = "*" + this.enemy.getAlias();
        }
        this.setText(text);
        super.H();
    }

    public EnemySettingsEntryRow(Enemy enemy) {
        super(EnemySettingsEntryRow.J.d, enemy.getName());
        this.enemy = enemy;
    }
}

