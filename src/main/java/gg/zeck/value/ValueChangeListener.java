package gg.zeck.value;

import gg.zeck.value.Value;

public interface ValueChangeListener<V extends Value<?, V>> {
    public void onValueChanged(V value);
}
