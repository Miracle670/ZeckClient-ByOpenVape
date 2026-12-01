package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.Enemy;
import gg.zeck.friend.ui.EnemySettingsFrame;
import gg.zeck.ui.click.component.GuiClickListener;

class EnemySettingsRemoveEntryClickHandler
implements GuiClickListener {
    final Enemy enemy;
    final EnemySettingsFrame frame;

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.saveAndStop();
        Zeck.INSTANCE.getEnemyManager().removeEnemy(this.enemy);
        this.frame.refreshEntries();
    }

    EnemySettingsRemoveEntryClickHandler(EnemySettingsFrame enemySettingsFrame, Enemy enemy) {
        this.frame = enemySettingsFrame;
        this.enemy = enemy;
    }
}
