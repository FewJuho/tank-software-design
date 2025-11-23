package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.entities.BulletModel;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class CollisionManager implements GameEventListener {
    @Autowired
    private final TiledMapTileLayer groundLayer;

    @Autowired
    private final List<TankModel> tanks;

    @Autowired
    private final List<TreeModel> obstacles;

    @Autowired
    private final List<BulletModel> bullets;

    @Autowired
    private final GameEventPublisher eventPublisher;

    public CollisionManager(TiledMapTileLayer groundLayer, List<TankModel> tanks,
        List<TreeModel> obstacles, GameEventPublisher eventPublisher) {
        this.groundLayer = groundLayer;
        this.tanks = tanks;
        this.obstacles = obstacles;
        this.bullets = new ArrayList<>();
        this.eventPublisher = eventPublisher;
    }

    public void update(float deltaTime) {
        Iterator<BulletModel> iterator = bullets.iterator();
        while (iterator.hasNext()) {
            BulletModel bullet = iterator.next();
            boolean shouldRemove = false;

            if (isOutOfBounds(bullet.getCoordinates()))
                shouldRemove = true;
            else if (checkObstacleCollision(bullet))
                shouldRemove = true;
            else {
                TankModel hitTank = checkTankCollision(bullet);
                if (hitTank != null && hitTank != bullet.getOwner()) {
                    hitTank.takeDamage(25);
                    shouldRemove = true;

                    if (!hitTank.isAlive())
                        eventPublisher.notifyTankDestroyed(hitTank);
                }
            }

            if (!shouldRemove && checkBulletCollision(bullet))
                shouldRemove = true;

            if (shouldRemove) {
                iterator.remove();
                bullet.setActive(false);
                eventPublisher.notifyBulletDestroyed(bullet);
            }
        }
    }

    private boolean isOutOfBounds(GridPoint2 position) {
        return position.x < 0 || position.x >= groundLayer.getWidth() ||
            position.y < 0 || position.y >= groundLayer.getHeight();
    }

    private boolean checkObstacleCollision(BulletModel bullet) {
        for (TreeModel obstacle : obstacles) {
            if (obstacle.getCoordinates().equals(bullet.getCoordinates()))
                return true;
        }
        return false;
    }

    private TankModel checkTankCollision(BulletModel bullet) {
        for (TankModel tank : tanks) {
            if (tank.getCoordinates().equals(bullet.getCoordinates()) && tank.isAlive())
                return tank;
        }
        return null;
    }

    private boolean checkBulletCollision(BulletModel bullet) {
        for (BulletModel otherBullet : bullets) {
            if (otherBullet != bullet &&
                otherBullet.isActive() &&
                otherBullet.getCoordinates().equals(bullet.getCoordinates())) {

                otherBullet.setActive(false);
                eventPublisher.notifyBulletDestroyed(otherBullet);
                return true;
            }
        }
        return false;
    }

    @Override
    public void onBulletCreated(BulletModel bullet) {
        bullets.add(bullet);
    }

    @Override
    public void onBulletDestroyed(BulletModel bullet) {
        bullets.remove(bullet);
    }

    @Override
    public void onTankDestroyed(TankModel tank) {
        tanks.remove(tank);
    }
}