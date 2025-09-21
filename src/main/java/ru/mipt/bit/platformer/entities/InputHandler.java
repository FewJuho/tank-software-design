package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.GridPoint2;

import static com.badlogic.gdx.Input.Keys.*;

public class InputHandler {
    private final Tank player;
    private final Tree obstacle;

    public InputHandler(Tank player, Tree obstacle) {
        this.player = player;
        this.obstacle = obstacle;
    }

    public void handleInput() {
        handleDirection(UP, W, this::incrementedY, 90f);
        handleDirection(LEFT, A, this::decrementedX, -180f);
        handleDirection(DOWN, S, this::decrementedY, -90f);
        handleDirection(RIGHT, D, this::incrementedX, 0f);
    }

    private void handleDirection(int primaryKey, int secondaryKey, DirectionCalculator directionCalculator, float rotation) {
        if (Gdx.input.isKeyPressed(primaryKey) || Gdx.input.isKeyPressed(secondaryKey)) {
            if (player.isMovementComplete()) {
                GridPoint2 newPosition = directionCalculator.calculate(player.getCoordinates());

                if (!obstacle.getCoordinates().equals(newPosition))
                    player.moveTo(newPosition, rotation);
                else
                    player.setRotation(rotation);
            }
        }
    }

    private GridPoint2 incrementedY(GridPoint2 point) {
        return new GridPoint2(point.x, point.y + 1);
    }

    private GridPoint2 decrementedX(GridPoint2 point) {
        return new GridPoint2(point.x - 1, point.y);
    }

    private GridPoint2 decrementedY(GridPoint2 point) {
        return new GridPoint2(point.x, point.y - 1);
    }

    private GridPoint2 incrementedX(GridPoint2 point) {
        return new GridPoint2(point.x + 1, point.y);
    }

    @FunctionalInterface
    private interface DirectionCalculator {
        GridPoint2 calculate(GridPoint2 currentPosition);
    }
}