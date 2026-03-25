package com.craftinginterpreters.lox;

public class VM {
    private Chunk chunk;
    private int ip;
    private final double[] stack = new double[256];
    private int stackTop;

    public enum InterpretResult {
        INTERPRET_OK,
        INTERPRET_COMPILE_ERROR,
        INTERPRET_RUNTIME_ERROR
    }

    public VM() {
        resetStack();
    }

    private void resetStack() {
        stackTop = 0;
    }

    private void push(double value) {
        stack[stackTop] = value;
        stackTop++;
    }

    private double pop() {
        stackTop--;
        return stack[stackTop];
    }

    public InterpretResult interpret(Chunk chunk) {
        this.chunk = chunk;
        this.ip = 0;
        return run();
    }

    private InterpretResult run() {
        while (true) {
            if (ip >= chunk.code.size()) return InterpretResult.INTERPRET_OK;

            System.out.print("          ");
            for (int i = 0; i < stackTop; i++) {
                System.out.print("[ " + stack[i] + " ]");
            }
            System.out.println();
            chunk.disassembleInstruction(ip);

            byte instruction = chunk.code.get(ip);
            ip++;

            if (instruction == OpCode.OP_CONSTANT.ordinal()) {
                int constantIndex = Byte.toUnsignedInt(chunk.code.get(ip));
                ip++;
                double constant = chunk.constants.values.get(constantIndex);
                push(constant);
            } else if (instruction == OpCode.OP_ADD.ordinal()) {
                double b = pop();
                double a = pop();
                push(a + b);
            } else if (instruction == OpCode.OP_SUBTRACT.ordinal()) {
                double b = pop();
                double a = pop();
                push(a - b);
            } else if (instruction == OpCode.OP_MULTIPLY.ordinal()) {
                double b = pop();
                double a = pop();
                push(a * b);
            } else if (instruction == OpCode.OP_DIVIDE.ordinal()) {
                double b = pop();
                double a = pop();
                push(a / b);
            } else if (instruction == OpCode.OP_NEGATE.ordinal()) {
                push(-pop());
            } else if (instruction == OpCode.OP_RETURN.ordinal()) {
                System.out.println(pop());
                return InterpretResult.INTERPRET_OK;
            }
        }
    }
}