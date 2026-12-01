package gg.zeck.friend;

import com.google.gson.JsonObject;
import gg.zeck.Zeck;
import gg.zeck.friend.Friend;
import gg.zeck.friend.TargetEntry;
import gg.zeck.friend.TargetType;

public abstract class FriendEntry
extends TargetEntry {
    private boolean targeted = true;
    private static int obfuscationState;

    public static void setFriendEntryObfuscationState(int state) {
        obfuscationState = state;
    }

    public String getAlias() {
        return this.getDisplayName();
    }

    public String getDisplayName() {
        return this.getName();
    }

    public static int getObfuscationConstant() {
        int state = FriendEntry.getFriendEntryObfuscationState();
        return 0;
    }

    public static int getFriendEntryObfuscationState() {
        return obfuscationState;
    }

    static {
        if (FriendEntry.getFriendEntryObfuscationState() == 0) {
            FriendEntry.setFriendEntryObfuscationState(29);
        }
    }

    public FriendEntry() {
        super(TargetType.FRIEND);
    }

    public boolean isPersistent() {
        return true;
    }

    public void setTargeted(boolean targeted) {
        this.targeted = targeted;
        Zeck.INSTANCE.getFriendManager().refreshPlayerNames();
    }

    public abstract Friend loadJson(JsonObject json);

    public boolean isTargeted() {
        return this.targeted;
    }

    public abstract JsonObject toJson();

    public abstract String getName();

}

