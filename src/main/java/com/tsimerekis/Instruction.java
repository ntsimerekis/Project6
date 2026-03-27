package com.tsimerekis;

import java.util.Map;

public abstract class Instruction {
    public abstract String toBinaryInstructionString();

    @Override
    public String toString() {
        return toBinaryInstructionString();
    }
}
