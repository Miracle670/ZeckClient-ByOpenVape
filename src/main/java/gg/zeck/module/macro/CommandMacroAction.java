package gg.zeck.module.macro;

import gg.zeck.module.macro.CommandMacro;
import gg.zeck.module.macro.MacroAction;
import gg.zeck.wrapper.impl.Minecraft;

class CommandMacroAction
implements MacroAction {
    private final CommandMacro macro;

    CommandMacroAction(CommandMacro commandMacro) {
        this.macro = commandMacro;
    }

    @Override
    public boolean isFinished() {
        return true;
    }

    @Override
    public void tick() {
        String name = this.macro.getName();
        if (name.startsWith("/") && gg.zeck.wrapper.impl.ForgeVersion.MC_1_20_6.d()) {
            Minecraft.a_xH_J().sendCommandMessage(name.substring(1));
        } else {
            Minecraft.a_xH_J().sendChatMessage(name);
        }
    }
}

