package ru.mipt.bit.platformer.generator;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomLevelGenerator implements LevelGenerator {
    private final Random random = new Random();
    private final int levelWidth = 10;
    private final int levelHeight = 8;
    private final int obstacleCount = 5;

    @Override
    public GridPoint2 generatePlayerPosition() {
        return new GridPoint2(
            random.nextInt(levelWidth - 2) + 1,
            random.nextInt(levelHeight - 2) + 1
        );
    }

    @Override
    public List<TreeModel> generateObstacles() {
        List<TreeModel> obstacles = new ArrayList<>();
        GridPoint2 playerPosition = generatePlayerPosition();

        for (int i = 0; i < obstacleCount; i++) {
            GridPoint2 obstaclePos;
            do {
                obstaclePos = new GridPoint2(
                    random.nextInt(levelWidth),
                    random.nextInt(levelHeight)
                );
            } while (obstaclePos.equals(playerPosition));

            obstacles.add(new TreeModel(obstaclePos));
        }

        return obstacles;
    }

    @Override
    public TankModel createPlayer(GridPoint2 position, float movementSpeed) {
        return new TankModel(position, movementSpeed);
    }

    @Override
    public int getLevelWidth() {
        return levelWidth;
    }

    @Override
    public int getLevelHeight() {
        return levelHeight;
    }
}