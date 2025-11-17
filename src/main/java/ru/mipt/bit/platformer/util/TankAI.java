package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;
import java.util.Random;

public class TankAI {
    private final TankModel tank;
    private final TiledMapTileLayer groundLayer;
    private final OccupationManager occupationManager;
    private final Random random;
    private float timeSinceLastCommand = 0f;
    private final float commandInterval = 1f;

    public TankAI(TankModel tank, TiledMapTileLayer groundLayer, OccupationManager occupationManager) {
        this.tank = tank;
        this.groundLayer = groundLayer;
        this.occupationManager = occupationManager;
        this.random = new Random();
    }

    public Command generateCommand(float deltaTime) {
        timeSinceLastCommand += deltaTime;

        if (timeSinceLastCommand >= commandInterval && tank.isMovementComplete()) {
            timeSinceLastCommand = 0f;
            return generateValidMoveCommand();
        }

        return null;
    }

    private Command generateValidMoveCommand() {
        Direction[] directions = Direction.values();

        for (int i = 0; i < directions.length; i++) {
            Direction direction = directions[random.nextInt(directions.length)];
            GridPoint2 newPosition = direction.calculateNewPosition(tank.getCoordinates());

            if (isPositionValid(newPosition))
                return new MoveCommand(tank, direction, groundLayer, occupationManager);
        }

        return null;
    }

    private boolean isPositionValid(GridPoint2 position) {
        return position.x >= 0 && position.x < groundLayer.getWidth() &&
            position.y >= 0 && position.y < groundLayer.getHeight() &&
            !occupationManager.isCellOccupiedByOtherTank(position, tank);
    }
}