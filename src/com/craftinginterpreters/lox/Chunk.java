package com.craftinginterpreters.lox;

import java.util.ArrayList;
import java.util.List;

public class Chunk {
    public final List<Byte> code = new ArrayList<>();
    public final List<Integer> lines = new ArrayList<>();
    public final ValueArray constants = new ValueArray();

    public void writeChunk(byte byteValue, int line) {
        code.add(byteValue);
        lines.add(line);
    }

    public int addConstant(double value) {
        return constants.writeValue(value);
    }

    public void disassembleChunk(String name) {
        System.out.println("== " + name + " ==");
        int offset = 0;
        while (offset < code.size()) {
            offset = disassembleInstruction(offset);
        }
    }

    public int disassembleInstruction(int offset) {
        System.out.print(String.format("%04d ", offset));
        if (offset > 0 && lines.get(offset).equals(lines.get(offset - 1))) {
            System.out.print("   | ");
        } else {
            System.out.print(String.format("%4d ", lines.get(offset)));
        }

        byte instruction = code.get(offset);
        if (instruction == OpCode.OP_RETURN.ordinal()) {
            System.out.println("OP_RETURN");
            return offset + 1;
        } else if (instruction == OpCode.OP_ADD.ordinal()) {
            System.out.println("OP_ADD");
            return offset + 1;
        } else if (instruction == OpCode.OP_SUBTRACT.ordinal()) {
            System.out.println("OP_SUBTRACT");
            return offset + 1;
        } else if (instruction == OpCode.OP_MULTIPLY.ordinal()) {
            System.out.println("OP_MULTIPLY");
            return offset + 1;
        } else if (instruction == OpCode.OP_DIVIDE.ordinal()) {
            System.out.println("OP_DIVIDE");
            return offset + 1;
        } else if (instruction == OpCode.OP_NEGATE.ordinal()) {
            System.out.println("OP_NEGATE");
            return offset + 1;
        } else if (instruction == OpCode.OP_CONSTANT.ordinal()) {
            int constant = Byte.toUnsignedInt(code.get(offset + 1));
            System.out.print("OP_CONSTANT      " + String.format("%4d [", constant));
            System.out.print(constants.values.get(constant));
            System.out.println("]");
            return offset + 2;
        } else {
            System.out.println("Unknown opcode " + instruction);
            return offset + 1;
        }
    }
}