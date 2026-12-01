package gg.zeck.module.macro;

import gg.zeck.module.Macro;
import gg.zeck.module.macro.CommandMacroAction;
import gg.zeck.module.macro.MacroAction;

public class CommandMacro
extends Macro {
    @Override
    public MacroAction createAction() {
        return new CommandMacroAction(this);
    }

    public CommandMacro(String name) {
        super(name);
    }
}

