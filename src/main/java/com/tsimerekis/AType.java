package com.tsimerekis;

public class AType extends Instruction {

    private final String address;

    public AType(String addr) {
        this.address = addr;
    }

    public String toBinaryInstructionString() {
        return "0" + address;
    }

}
