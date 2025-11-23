package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.util.Direction;
import ru.mipt.bit.platformer.util.GameEventListener;
import ru.mipt.bit.platformer.util.GameObject;
import ru.mipt.bit.platformer.util.Healthable;
import ru.mipt.bit.platformer.util.TankController;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class TankModel extends GameObject implements TankController, Healthable {
    private GridPoint2 destinationCoordinates;
    private float movementProgress = 1f;
    private Direction facingDirection;
    private final List<BulletModel> bullets;
    private float shootCooldown = 0f;
    private final float shootCooldownTime = 0.5f;
    private final float movementSpeed;

    private int health = 100;
    private final int maxHealth = 100;

    private final List<GameEventListener> listeners = new ArrayList<>();

    public void addEventListener(GameEventListener listener) {
        listeners.add(listener);
    }

    public void removeEventListener(GameEventListener listener) {
        listeners.remove(listener);
    }

    private void notifyBulletCreated(BulletModel bullet) {
        for (GameEventListener listener : listeners)
            listener.onBulletCreated(bullet);
    }

    public void setFacingDirection(Direction direction) {
        this.facingDirection = direction;
    }

    public TankModel(@Value("#{new com.badlogic.gdx.math.GridPoint2(1, 1)}") GridPoint2 initialPosition,
        @Value("${tank.movement.speed:0.4}") float movementSpeed) {
        super(initialPosition);
        this.destinationCoordinates = new GridPoint2(initialPosition);
        this.facingDirection = Direction.RIGHT;
        this.bullets = new ArrayList<>();
        this.movementSpeed = movementSpeed;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }

    public void setHealth(int health) {
        this.health = Math.min(Math.max(health, 0), maxHealth);
    }

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void move(Direction direction, TiledMapTileLayer groundLayer) {
        if (isMovementComplete()) {
            GridPoint2 newPosition = direction.calculateNewPosition(coordinates);
            destinationCoordinates.set(newPosition);
            movementProgress = 0f;
            facingDirection = direction;
        }
    }

    @Override
    public void shoot() {
        if (shootCooldown <= 0f) {
            GridPoint2 bulletPosition = coordinates;
            BulletModel bullet = new BulletModel(bulletPosition, facingDirection, 0.1f, this);
            bullets.add(bullet);
            shootCooldown = shootCooldownTime;

            notifyBulletCreated(bullet);
        }
    }

    @Override
    public void update(float deltaTime) {
        if (movementProgress < 1f) {
            movementProgress = Math.min(movementProgress + deltaTime / movementSpeed, 1f);
            if (movementProgress >= 1f)
                coordinates.set(destinationCoordinates);
        }

        if (shootCooldown > 0f)
            shootCooldown -= deltaTime;

        for (int i = bullets.size() - 1; i >= 0; i--) {
            BulletModel bullet = bullets.get(i);
            bullet.update(deltaTime);
            if (!bullet.isActive())
                bullets.remove(i);
        }
    }

    @Override
    public boolean isMovementComplete() {
        return movementProgress >= 1f;
    }

    public GridPoint2 getDestinationCoordinates() {
        return destinationCoordinates;
    }

    public GridPoint2 getOldPositionWhenMoving() {
        if (!isMovementComplete()) {
            Direction inverseDirection = getInverseDirection(facingDirection);
            return inverseDirection.calculateNewPosition(destinationCoordinates);
        }
        return new GridPoint2(coordinates);
    }

    private Direction getInverseDirection(Direction direction) {
        switch (direction) {
            case UP:
                return Direction.DOWN;
            case DOWN:
                return Direction.UP;
            case LEFT:
                return Direction.RIGHT;
            case RIGHT:
                return Direction.LEFT;
            default:
                return direction;
        }
    }

    public float getMovementProgress() {
        return movementProgress;
    }

    public Direction getFacingDirection() {
        return facingDirection;
    }

    public List<BulletModel> getBullets() {
        return bullets;
    }
}