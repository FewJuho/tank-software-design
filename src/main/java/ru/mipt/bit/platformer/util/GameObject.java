package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

public abstract class GameObject {
    protected GridPoint2 coordinates;
    protected Rectangle bounds;

    public GameObject(GridPoint2 initialPosition) {
        this.coordinates = new GridPoint2(initialPosition);
        this.bounds = new Rectangle();
    }

    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public abstract void update(float deltaTime);
}
