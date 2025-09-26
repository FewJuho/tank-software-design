package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;

import static com.badlogic.gdx.Input.Keys.*;

public class InputHandler {
    private final Tank player;
    private final Tree obstacle;

    public InputHandler(Tank player, Tree obstacle) {
        this.player = player;
        this.obstacle = obstacle;
    }

    public enum Direction {
        LEFT, RIGHT, UP, DOWN;
    }

    public void handleInput() {
        handleDirection(UP, W,90f);
        handleDirection(LEFT, A,-180f);
        handleDirection(DOWN, S, -90f);
        handleDirection(RIGHT, D, 0f);

        if (Gdx.input.isKeyPressed(SPACE) || Gdx.input.isKeyPressed(CONTROL_LEFT))
            player.shoot(getDirectionByRotation(player.getRotation()));
    }

    private void handleDirection(int primaryKey, int secondaryKey, float rotation) {
        if (Gdx.input.isKeyPressed(primaryKey) || Gdx.input.isKeyPressed(secondaryKey)) {
            if (player.isMovementComplete()) {
                GridPoint2 newPosition = getMoveByRotation(rotation).calculate(player.getCoordinates());

                if (checkLayerBorders(newPosition, player.getGroundLayer()) && !obstacle.getCoordinates().equals(newPosition))
                    player.moveTo(newPosition, rotation);
                else
                    player.setRotation(rotation);
            }
        }
    }

    public static Direction getDirectionByRotation(float rotation) {
        switch ((int)rotation) {
            case 0:
                return Direction.RIGHT;
            case -90:
                return Direction.DOWN;
            case -180:
                return Direction.LEFT;
            case 90:
                return Direction.UP;
            default:
                throw new IllegalArgumentException("Unknown rotation: " + rotation);
        }
    }

    public static DirectionCalculator getMoveByRotation(float rotation) {
        switch (getDirectionByRotation(rotation)) {
            case UP:
                return point -> new GridPoint2(point.x, point.y + 1);
            case DOWN:
                return point -> new GridPoint2(point.x, point.y - 1);
            case LEFT:
                return point -> new GridPoint2(point.x - 1, point.y);
            case RIGHT:
                return point -> new GridPoint2(point.x + 1, point.y);
            default:
                throw new IllegalArgumentException("Unknown direction: " + getDirectionByRotation(rotation));
        }
    }

    public static boolean checkLayerBorders(GridPoint2 coordinates, TiledMapTileLayer groundLayer) {
        return coordinates.x >= 0 && coordinates.x < groundLayer.getWidth() &&
            coordinates.y >= 0 && coordinates.y < groundLayer.getHeight();
    }

    @FunctionalInterface
    public interface DirectionCalculator {
        GridPoint2 calculate(GridPoint2 currentPosition);
    }
}