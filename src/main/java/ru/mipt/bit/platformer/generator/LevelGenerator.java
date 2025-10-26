package ru.mipt.bit.platformer.generator;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.util.List;

public interface LevelGenerator {
    GridPoint2 generatePlayerPosition();

    List<TreeModel> generateObstacles();

    TankModel createPlayer(GridPoint2 position, float movementSpeed);

    default int getLevelWidth() {
        return 10;
    }

    default int getLevelHeight() {
        return 8;
    }
}