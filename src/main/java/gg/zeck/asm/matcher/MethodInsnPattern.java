package gg.zeck.asm.matcher;

import gg.zeck.asm.matcher.InstructionPattern;
import org.objectweb.asm.tree.MethodInsnNode;

public class MethodInsnPattern
extends InstructionPattern {
    public MethodInsnPattern(int opcode, String owner, String name, String descriptor) {
        super(opcode, owner, name, descriptor);
    }

    public static MethodInsnPattern fromNode(MethodInsnNode methodInstruction) {
        return new MethodInsnPattern(methodInstruction.getOpcode(), methodInstruction.owner, methodInstruction.name, methodInstruction.desc);
    }
}
