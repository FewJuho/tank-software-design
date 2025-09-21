package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createBoundingRectangle;
import static ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter;

public class Tank {
    private final Texture texture;
    private final TextureRegion graphics;
    private final Rectangle rectangle;
    private GridPoint2 coordinates;
    private GridPoint2 destinationCoordinates;
    private float movementProgress = 1f;
    private float rotation;

    public Tank(String texturePath, GridPoint2 initialPosition, TiledMapTileLayer groundLayer) {
        texture = new Texture(texturePath);
        graphics = new TextureRegion(texture);
        rectangle = createBoundingRectangle(graphics);
        coordinates = new GridPoint2(initialPosition);
        destinationCoordinates = new GridPoint2(initialPosition);
        moveRectangleAtTileCenter(groundLayer, rectangle, coordinates);
    }

    public void updatePosition(TileMovement tileMovement) {
        tileMovement.moveRectangleBetweenTileCenters(rectangle, coordinates, destinationCoordinates, movementProgress);
    }

    public void updateMovementProgress(float deltaTime, float movementSpeed) {
        if (movementProgress < 1f) {
            movementProgress = Math.min(movementProgress + deltaTime / movementSpeed, 1f);
            if (movementProgress >= 1f)
                coordinates.set(destinationCoordinates);
        }
    }

    public void moveTo(GridPoint2 newDest, float newRotation) {
        destinationCoordinates.set(newDest);
        movementProgress = 0f;
        rotation = newRotation;
    }

    public boolean isMovementComplete() {
        return movementProgress >= 1f;
    }

    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    public float getRotation() {
        return rotation;
    }

    public void setRotation(float rotation) {
        this.rotation = rotation;
    }

    public TextureRegion getGraphics() {
        return graphics;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void dispose() {
        texture.dispose();
    }
}