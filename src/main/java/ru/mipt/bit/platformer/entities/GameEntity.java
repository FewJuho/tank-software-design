package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

public interface GameEntity {
    GridPoint2 getCoordinates();

    Rectangle getBounds();

    void update(float deltaTime);
}