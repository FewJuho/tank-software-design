package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.entities.GameEntity;

public abstract class GameObject implements GameEntity {
    protected GridPoint2 coordinates;
    protected Rectangle bounds;

    public GameObject(GridPoint2 initialPosition) {
        this.coordinates = new GridPoint2(initialPosition);
        this.bounds = new Rectangle();
    }

    @Override
    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    @Override
    public Rectangle getBounds() {
        return bounds;
    }

    @Override
    public abstract void update(float deltaTime);
}