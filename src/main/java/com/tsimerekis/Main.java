package com.tsimerekis;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<String> lines;

        try {
            lines = Files.readAllLines(Paths.get("RectL.asm"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        lines = lines.stream()
                .map(Main::trimInstruction)
                .toList();

        Map<String, Integer> symbolTable = new HashMap<>();
        insertKnownSymbols(symbolTable);
        generateSymbolsForLabels(lines, symbolTable);
        generateSymbolsForAInstructions(lines, symbolTable);

        final InstructionFactory instructionFactory = new InstructionFactory(symbolTable);

        final List<Instruction> instructions = lines.stream()
                        .map(instructionFactory::generateInstruction)
                        .filter(Optional::isPresent)
                        .map(Optional::get)
                        .toList();

        instructions.forEach(System.out::println);

        PrintStream ps;

        try {
            ps = new PrintStream(new FileOutputStream("RectL-ASM.hack"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        instructions.forEach(ps::println);

        ps.close();

        System.out.println(symbolTable);

    }
    public static void insertKnownSymbols(Map<String, Integer> symbolTable) {
        symbolTable.put("SP", 0);
        symbolTable.put("LCL", 1);
        symbolTable.put("ARG", 2);
        symbolTable.put("THIS", 3);
        symbolTable.put("THAT", 4);

        symbolTable.put("R0", 0);
        symbolTable.put("R1", 1);
        symbolTable.put("R2", 2);
        symbolTable.put("R3", 3);
        symbolTable.put("R4", 4);
        symbolTable.put("R5", 5);
        symbolTable.put("R6", 6);
        symbolTable.put("R7", 7);
        symbolTable.put("R8", 8);
        symbolTable.put("R9", 9);
        symbolTable.put("R10", 10);
        symbolTable.put("R11", 11);
        symbolTable.put("R12", 12);
        symbolTable.put("R13", 13);
        symbolTable.put("R14", 14);
        symbolTable.put("R15", 15);

        symbolTable.put("SCREEN", 16384);
        symbolTable.put("KBD", 24576);
    }

    public static void generateSymbolsForLabels(List<String> assembly, Map<String, Integer> symbolTable) {
        int instructionCount = 0;

        final Pattern labelPattern = Pattern.compile("\\((?!\\d+\\))([\\w\\.\\$:]+)\\)");

        for (final String line : assembly) {
            final Matcher matcher = labelPattern.matcher(line);
            if (!matcher.matches() && !line.isEmpty()) {
                instructionCount++;
            } else if (matcher.matches()) {
                symbolTable.put(matcher.group(1), instructionCount);
            }
        }
    }

    public static void generateSymbolsForAInstructions(List<String> assembly, Map<String, Integer> symbolTable) {
//        final Pattern AInstructionPattern = Pattern.compile("^@([a-zA-Z._$:][\\w._$:]*|\\d+)$");
        final Pattern AInstructionPattern = Pattern.compile("^@([a-zA-Z._$:][\\w._$:]*)$");


        int latestAvailableAddr = 16;

        for (final String line : assembly) {
            Matcher matcher = AInstructionPattern.matcher(line);
            if (matcher.matches()) {
                final String label = matcher.group(1);
                if (!symbolTable.containsKey(label)) {
                    symbolTable.put(label, latestAvailableAddr++);
                }
            }
        }
    }

    public static String trimInstruction(String instruction) {
        final String strippedInstruction = instruction.trim();
        final int commentStart = strippedInstruction.indexOf('/');

        return strippedInstruction.substring(0, commentStart != -1 ? commentStart : strippedInstruction.length());
    }
}