package ru.mipt.bit.platformer.util;

import ru.mipt.bit.platformer.entities.BulletModel;
import ru.mipt.bit.platformer.entities.TankModel;

import java.util.ArrayList;
import java.util.List;

public class LevelEventPublisher implements GameEventPublisher, GameEventListener {
    private final List<GameEventListener> listeners = new ArrayList<>();

    @Override
    public void addEventListener(GameEventListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeEventListener(GameEventListener listener) {
        listeners.remove(listener);
    }

    @Override
    public void notifyBulletCreated(BulletModel bullet) {
        for (GameEventListener listener : listeners)
            listener.onBulletCreated(bullet);
    }

    @Override
    public void notifyBulletDestroyed(BulletModel bullet) {
        for (GameEventListener listener : listeners)
            listener.onBulletDestroyed(bullet);
    }

    @Override
    public void notifyTankDestroyed(TankModel tank) {
        for (GameEventListener listener : listeners)
            listener.onTankDestroyed(tank);
    }

    @Override
    public void onBulletCreated(BulletModel bullet) {
        notifyBulletCreated(bullet);
    }

    @Override
    public void onBulletDestroyed(BulletModel bullet) {
        notifyBulletDestroyed(bullet);
    }

    @Override
    public void onTankDestroyed(TankModel tank) {
        notifyTankDestroyed(tank);
    }
}