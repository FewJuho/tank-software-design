package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import ru.mipt.bit.platformer.util.TileMovement;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createBoundingRectangle;
import static ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter;

public class Bullet {
    private final Texture texture;
    private final TextureRegion graphics;
    private final Rectangle rectangle;
    private final float bulletSpeed;
    private float rotation;
    private boolean active;
    private GridPoint2 coordinates;
    private GridPoint2 destinationCoordinates;
    private float movementProgress = 1f;
    private final TiledMapTileLayer groundLayer;

    public Bullet(String texturePath, GridPoint2 initialPosition, float rotate, float speed, TiledMapTileLayer layer) {
        texture = new Texture(texturePath);
        graphics = new TextureRegion(texture);
        rectangle = createBoundingRectangle(graphics);
        coordinates = new GridPoint2(initialPosition);
        destinationCoordinates = new GridPoint2(InputHandler.getMoveByRotation(rotate).calculate(initialPosition));
        bulletSpeed = speed;
        rotation = rotate;
        active = true;
        groundLayer = layer;

        moveRectangleAtTileCenter(groundLayer, rectangle, coordinates);
    }

    public void update(float delta, TiledMapTileLayer groundLayer, TileMovement tileMovement) {
        if (!active) return;

        updateBulletPosition(tileMovement);
        updateMovementProgress(delta, bulletSpeed);

        if (movementProgress >= 1f) {
            coordinates.set(destinationCoordinates);

            if (!InputHandler.checkLayerBorders(coordinates, groundLayer)) {
                active = false;
                return;
            }

            GridPoint2 nextPosition = InputHandler.getMoveByRotation(rotation).calculate(coordinates);

            if (InputHandler.checkLayerBorders(nextPosition, groundLayer)) {
                destinationCoordinates.set(nextPosition);
                movementProgress = 0f;
            } else
                active = false;
        }
    }

    public void updateBulletPosition(TileMovement tileMovement) {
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    public TextureRegion getGraphics() {
        return graphics;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public float getRotation() {
        return rotation;
    }

    public void dispose() {
        texture.dispose();
    }
}