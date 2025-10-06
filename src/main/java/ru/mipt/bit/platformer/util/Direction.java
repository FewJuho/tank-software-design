package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.math.GridPoint2;

public enum Direction {
    UP(0, 1, 90f),
    DOWN(0, -1, -90f),
    LEFT(-1, 0, -180f),
    RIGHT(1, 0, 0f);

    private final GridPoint2 vector;
    private final float rotation;

    Direction(int x, int y, float rotation) {
        this.vector = new GridPoint2(x, y);
        this.rotation = rotation;
    }

    public GridPoint2 getVector() {
        return new GridPoint2(vector);
    }

    public float getRotation() {
        return rotation;
    }

    public GridPoint2 calculateNewPosition(GridPoint2 currentPosition) {
        return new GridPoint2(currentPosition.x + vector.x, currentPosition.y + vector.y);
    }

    public static Direction fromRotation(float rotation) {
        for (Direction direction : values()) {
            if (direction.rotation == rotation)
                return direction;
        }
        throw new IllegalArgumentException("Unknown rotation: " + rotation);
    }
}