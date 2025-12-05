package com.diyengineered.aoc2025.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Day1 {

    public void solve() {
        // Puzzle starts at position 50
        Lock lock = new Lock(50, 0);

        List<Lock.Tick> ticks = readInputTicks();
        ticks.forEach(lock::applyTick);

        System.out.println("The result for day 1 is " + lock.getResultCounter());
    }

    private List<Lock.Tick> readInputTicks() {
        List<Lock.Tick> ticks = new ArrayList<>();
        try (Stream<String> lines = Files.lines(Paths.get("/home/rouven/_private_ws/Advent-of-Code-2025/src/main/java/com/diyengineered/aoc2025/day1/Day_1_Combinations"))) { // TODO: Remove full path
            List<Lock.Tick> ticksReadFromFile = lines.map(this::mapToTick).toList();
            ticks.addAll(ticksReadFromFile);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return ticks;
    }

    private Lock.Tick mapToTick(String line) {
        String[] splitLine = line.split("[a-zA-Z]");
        if (splitLine.length != 2) {
            System.out.println("Error converting line to Tick");
        }

        TickDirection direction = splitLine[0].equalsIgnoreCase("L") ? TickDirection.LEFT : TickDirection.RIGHT;
        int stepCount = Integer.parseInt(splitLine[1]);

        return new Lock.Tick(direction, stepCount);
    }

}
