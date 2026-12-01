package gg.zeck.input;

import gg.zeck.input.InputEventDispatcher;
import gg.zeck.input.InputEventHandler;
import gg.zeck.input.KeyboardCodeUtil;

public class ExtendedMouseButtonPressInputHandler
implements InputEventHandler {
    @Override
    public boolean handle(long buttonMetadata, long secondArgument) {
        return InputEventDispatcher.getInstance().getMouseState().setButtonState(KeyboardCodeUtil.decodeExtendedMouseButton(buttonMetadata), true);
    }
}
