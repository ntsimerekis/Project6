package com.tsimerekis;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InstructionFactory {

    private final Map<String, Integer> symbolTable;

    private final Pattern numPattern = Pattern.compile("[0-9]+");

//    private final Pattern aTypePattern = Pattern.compile("^@(?!\\d+$)(\\w+)$");
    private final Pattern aTypePattern = Pattern.compile("^@([a-zA-Z._$:][\\w._$:]*|\\d+)$");

    private final Pattern cTypePattern = Pattern.compile("^(?:(?<dest>[AMD]{1,3})=)?(?<comp>[-+!&|01AMD]{1,3})(?:;(?<jump>[A-Z]{3}))?$");

    public InstructionFactory(Map<String, Integer> symbolTable) {
        this.symbolTable = symbolTable;
    }

    public Optional<Instruction> generateInstruction(String instruction) {
        final Matcher aMatcher = aTypePattern.matcher(instruction);
        final Matcher cMatcher = cTypePattern.matcher(instruction);

        if (aMatcher.matches()) {
            final String addr;

            String tmpAddr = aMatcher.group(1);
            Matcher numMatcher = numPattern.matcher(tmpAddr);
            if (!numMatcher.matches()) {
                addr = String.format("%15s", Integer.toBinaryString(symbolTable.get(tmpAddr))).replace(' ', '0');
            } else {
                final int decimalAddress = Integer.parseInt(numMatcher.group(0));
                addr = String.format("%15s", Integer.toBinaryString(decimalAddress)).replace(' ', '0');
            }

            return Optional.of(new AType(addr));
        } else if (cMatcher.matches()) {
            return Optional.of(new CType(cMatcher.group("dest"), cMatcher.group("comp"), cMatcher.group("jump")));
        }

        return Optional.empty();
    }
}
