package ru.mipt.bit.platformer.util;

import ru.mipt.bit.platformer.entities.BulletModel;
import ru.mipt.bit.platformer.entities.TankModel;

public interface GameEventPublisher {
    void addEventListener(GameEventListener listener);

    void removeEventListener(GameEventListener listener);

    void notifyBulletCreated(BulletModel bullet);

    void notifyBulletDestroyed(BulletModel bullet);

    void notifyTankDestroyed(TankModel tank);
}