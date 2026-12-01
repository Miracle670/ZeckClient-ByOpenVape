package gg.zeck.input;

import gg.zeck.input.InputEventDispatcher;
import gg.zeck.input.InputEventHandler;
import gg.zeck.input.Win32InputConstants;

public class MouseMoveInputHandler
implements InputEventHandler {
    @Override
    public boolean handle(long firstArgument, long packedCoordinates) {
        short mouseX = Win32InputConstants.extractLowWord(packedCoordinates);
        short mouseY = Win32InputConstants.extractHighWord(packedCoordinates);
        return InputEventDispatcher.getInstance().getMouseState().updateCursorPosition(mouseX, mouseY);
    }
}
