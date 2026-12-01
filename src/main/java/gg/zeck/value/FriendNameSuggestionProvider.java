package gg.zeck.value;

import gg.zeck.Zeck;
import gg.zeck.value.AbstractListValueSuggestionProvider;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.UnmodifiableView;

public class FriendNameSuggestionProvider
extends AbstractListValueSuggestionProvider {
    @Override
    public @UnmodifiableView List<String> getValues() {
        return new ArrayList<String>(Zeck.INSTANCE.getPublicProfileManager().getTags());
    }
}
