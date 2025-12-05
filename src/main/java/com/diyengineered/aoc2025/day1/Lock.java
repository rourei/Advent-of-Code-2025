package com.diyengineered.aoc2025.day1;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
class Lock {

    private int position;
    private int resultCounter;

    void applyTick(Tick tick) {
        switch (tick.direction) {
            case LEFT -> tickLeft(tick.stepCount);
            case RIGHT -> tickRight(tick.stepCount);
        }
    }

    private void tickLeft(int stepCount) {
        int newPosition = position;

        for (int i = 0; i < stepCount; i++) {
            newPosition--;
            if (newPosition == -1) {
                newPosition = 99;
            }
        }

        updatePositionAndCounter(newPosition);
    }

    private void tickRight(int stepCount) {
        int newPosition = position;

        for (int i = 0; i < stepCount; i++) {
            newPosition++;
            if (newPosition == 100) {
                newPosition = 0;
            }
        }

        updatePositionAndCounter(newPosition);
    }

    private void updatePositionAndCounter(int newPosition) {
        if (newPosition == 0) {
            resultCounter++;
        }
        position = newPosition;
    }

    record Tick(TickDirection direction, int stepCount) {

    }

}
