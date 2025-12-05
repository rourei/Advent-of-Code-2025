package com.diyengineered.aoc2025.day1;

import java.util.ArrayList;
import java.util.List;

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

        for (String inputCombination : PuzzleInput.getCombinations()) {
            ticks.add(mapToTick(inputCombination));
        }

        return ticks;
    }

    private Lock.Tick mapToTick(String line) {
        String[] splitLine = line.split("", 2);

        TickDirection direction = splitLine[0].equalsIgnoreCase("L") ? TickDirection.LEFT : TickDirection.RIGHT;
        int stepCount = Integer.parseInt(splitLine[1]);

        return new Lock.Tick(direction, stepCount);
    }

}
