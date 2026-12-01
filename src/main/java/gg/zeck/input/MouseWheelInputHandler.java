package gg.zeck.input;

import gg.zeck.input.InputEventDispatcher;
import gg.zeck.input.InputEventHandler;
import gg.zeck.input.Win32InputConstants;

public class MouseWheelInputHandler
implements InputEventHandler {
    @Override
    public boolean handle(long packedWheelMetadata, long secondArgument) {
        short scrollDelta = Win32InputConstants.extractHighWord(packedWheelMetadata);
        return InputEventDispatcher.getInstance().getMouseState().setScrollDelta(scrollDelta);
    }
}
