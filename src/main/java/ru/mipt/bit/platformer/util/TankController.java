package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.util.Direction;

public interface TankController {
    void move(Direction direction, TiledMapTileLayer groundLayer);

    void shoot();

    boolean isMovementComplete();

    GridPoint2 getCoordinates();
}