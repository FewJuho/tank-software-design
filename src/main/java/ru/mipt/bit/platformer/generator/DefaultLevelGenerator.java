package ru.mipt.bit.platformer.generator;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.util.Arrays;
import java.util.List;

public class DefaultLevelGenerator implements LevelGenerator {
    @Override
    public GridPoint2 generatePlayerPosition() {
        return new GridPoint2(1, 1);
    }

    @Override
    public List<TreeModel> generateObstacles() {
        return Arrays.asList(new TreeModel(new GridPoint2(1, 3)));
    }

    @Override
    public TankModel createPlayer(GridPoint2 position, float movementSpeed) {
        return new TankModel(position, movementSpeed);
    }
}