package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.BulletModel;
import ru.mipt.bit.platformer.entities.TankModel;

import java.util.HashMap;
import java.util.Map;

public class OccupationManager implements GameEventListener {
    private final Map<GridPoint2, TankModel> occupiedCells = new HashMap<>();

    public boolean isCellOccupied(GridPoint2 cell) {
        return occupiedCells.containsKey(cell);
    }

    public boolean isCellOccupiedByOtherTank(GridPoint2 cell, TankModel requestingTank) {
        TankModel occupyingTank = occupiedCells.get(cell);
        return occupyingTank != null && occupyingTank != requestingTank;
    }

    public void occupyCell(GridPoint2 cell, TankModel tank) {
        occupiedCells.put(new GridPoint2(cell), tank);
    }

    public void freeCell(GridPoint2 cell) {
        occupiedCells.remove(cell);
    }

    public void updateTankPosition(TankModel tank, GridPoint2 oldPosition, GridPoint2 newPosition) {
        freeCell(oldPosition);
        occupyCell(newPosition, tank);

        if (!tank.isMovementComplete())
            occupyCell(tank.getDestinationCoordinates(), tank);
    }

    @Override
    public void onBulletCreated(BulletModel bullet) {
        // NO-OP
    }

    @Override
    public void onBulletDestroyed(BulletModel bullet) {
        // NO-OP
    }

    @Override
    public void onTankDestroyed(TankModel tank) {
        GridPoint2 position = tank.getCoordinates();
        occupiedCells.remove(position);

        if (!tank.isMovementComplete()) {
            GridPoint2 destination = tank.getDestinationCoordinates();
            occupiedCells.remove(destination);
        }
    }
}