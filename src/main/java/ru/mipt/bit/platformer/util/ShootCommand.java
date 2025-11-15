package ru.mipt.bit.platformer.util;

import ru.mipt.bit.platformer.entities.TankModel;

public class ShootCommand implements Command {
    private final TankModel tank;
    private final Direction direction;

    public ShootCommand(TankModel tank, Direction direction) {
        this.tank = tank;
        this.direction = direction;
    }

    @Override
    public void execute() {
        tank.setFacingDirection(direction);
        tank.shoot();
    }
}