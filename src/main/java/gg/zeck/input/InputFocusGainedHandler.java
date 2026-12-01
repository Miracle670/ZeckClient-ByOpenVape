package gg.zeck.input;

import gg.zeck.input.InputEventDispatcher;
import gg.zeck.input.InputEventHandler;

public class InputFocusGainedHandler
implements InputEventHandler {
    @Override
    public boolean handle(long windowHandle, long focusState) {
        InputEventDispatcher.getInstance().getFocusState().markFocused();
        return false;
    }
}
