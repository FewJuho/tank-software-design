package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.util.Direction;
import ru.mipt.bit.platformer.util.GameObject;

public class BulletModel extends GameObject {
    private final Direction direction;
    private final float speed;
    private boolean active = true;
    private final TankModel owner;

    public BulletModel(GridPoint2 initialPosition, Direction direction, float speed, TankModel owner) {
        super(initialPosition);
        this.direction = direction;
        this.speed = speed;
        this.owner = owner;
    }

    @Override
    public void update(float deltaTime) {
        if (active) {
            GridPoint2 newPosition = direction.calculateNewPosition(coordinates);
            coordinates.set(newPosition);
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Direction getDirection() {
        return direction;
    }

    public TankModel getOwner() {
        return owner;
    }
}