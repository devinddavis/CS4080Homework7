package com.craftinginterpreters.lox;

public class Lox {
    public static void main(String[] args) {
        VM vm = new VM();
        Chunk chunk = new Chunk();

        int constant = chunk.addConstant(1.2);
        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal(), 123);
        chunk.writeChunk((byte) constant, 123);

        constant = chunk.addConstant(3.4);
        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal(), 123);
        chunk.writeChunk((byte) constant, 123);

        chunk.writeChunk((byte) OpCode.OP_ADD.ordinal(), 123);

        constant = chunk.addConstant(5.6);
        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal(), 123);
        chunk.writeChunk((byte) constant, 123);

        chunk.writeChunk((byte) OpCode.OP_DIVIDE.ordinal(), 123);
        chunk.writeChunk((byte) OpCode.OP_NEGATE.ordinal(), 123);

        chunk.writeChunk((byte) OpCode.OP_RETURN.ordinal(), 123);

        vm.interpret(chunk);
    }
}