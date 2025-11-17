package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;

public class MoveCommand implements Command {
    private final TankModel tank;
    private final Direction direction;
    private final TiledMapTileLayer groundLayer;
    private final OccupationManager occupationManager;

    public MoveCommand(TankModel tank, Direction direction, TiledMapTileLayer groundLayer,
        OccupationManager occupationManager) {
        this.tank = tank;
        this.direction = direction;
        this.groundLayer = groundLayer;
        this.occupationManager = occupationManager;
    }

    @Override public void execute() {
        if (tank.isMovementComplete()) {
            GridPoint2 newPosition = direction.calculateNewPosition(tank.getCoordinates());
            if (isPositionValid(newPosition)) {
                tank.move(direction, groundLayer);

                GridPoint2 oldPosition = new GridPoint2(tank.getCoordinates());
                occupationManager.updateTankPosition(tank, oldPosition, newPosition);
            }
        }
    }

    private boolean isPositionValid(GridPoint2 position) {
        if (position.x < 0 || position.x >= groundLayer.getWidth() ||
            position.y < 0 || position.y >= groundLayer.getHeight()) {
            return false;
        }

        if (occupationManager.isCellOccupiedByOtherTank(position, tank))
            return false;

        return true;
    }
}