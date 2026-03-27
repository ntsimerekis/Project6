package com.tsimerekis;

import java.util.HashMap;
import java.util.Map;

public class CType extends Instruction {
    private static final Map<String, String> compMap = new HashMap<>();

    private static final Map<String, String> jmpMap = new HashMap<>();

    static {
        compMap.put("0",  "101010");
        compMap.put("1",  "111111");
        compMap.put("-1", "111010");
        compMap.put("D",  "001100");
        compMap.put("A",  "110000"); //
        compMap.put("M",  "110000");
        compMap.put("!D", "001101");
        compMap.put("!A", "110001");
        compMap.put("!M", "110001");
        compMap.put("-D", "001111");
        compMap.put("-A", "110011");
        compMap.put("-M", "110011");
        compMap.put("D+1","011111");
        compMap.put("A+1","110111");
        compMap.put("M+1","110111");
        compMap.put("D-1","001110");
        compMap.put("A-1","110010");
        compMap.put("M-1","110010");
        compMap.put("D+A","000010");
        compMap.put("D+M","000010");
        compMap.put("D-A","010011");
        compMap.put("D-M","010011");
        compMap.put("A-D","000111");
        compMap.put("M-D","000111");
        compMap.put("D&A","000000");
        compMap.put("D&M","000000");
        compMap.put("D|A", "010101");
        compMap.put("D|M", "010101");

        jmpMap.put(null,  "000");
        jmpMap.put("JGT", "001");
        jmpMap.put("JEQ", "010");
        jmpMap.put("JGE", "011");
        jmpMap.put("JLT", "100");
        jmpMap.put("JNE", "101");
        jmpMap.put("JLE", "110");
        jmpMap.put("JMP", "111");
    }

    private String jBits;

    private String dBits = "";

    private String cBits;

    private String aBit;

    public CType(String dest, String comp, String jmp) {

        cBits = compMap.get(comp);

        if (comp.contains("M")) {
            this.aBit = "1";
        } else {
            this.aBit = "0";
        }

        if (dest != null) {
            if (dest.contains("A")) {
                dBits += "1";
            } else {
                dBits += "0";
            }

            if (dest.contains("D")) {
                dBits += "1";
            } else {
                dBits += "0";
            }

            if (dest.contains("M")) {
                dBits += "1";
            } else {
                dBits += "0";
            }
        } else {
            dBits = "000";
        }

        jBits = jmpMap.get(jmp);
    }

    public String toBinaryInstructionString() {
        return "111" + aBit + cBits + dBits + jBits;
    }
}
