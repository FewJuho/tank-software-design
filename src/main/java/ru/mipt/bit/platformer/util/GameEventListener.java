package ru.mipt.bit.platformer.util;

import ru.mipt.bit.platformer.entities.BulletModel;
import ru.mipt.bit.platformer.entities.TankModel;

public interface GameEventListener {
    void onBulletCreated(BulletModel bullet);

    void onBulletDestroyed(BulletModel bullet);

    void onTankDestroyed(TankModel tank);
}