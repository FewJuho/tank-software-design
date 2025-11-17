package ru.mipt.bit.platformer.generator;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public interface LevelGenerator {
    GridPoint2 generatePlayerPosition();

    List<TreeModel> generateObstacles();

    TankModel createPlayer(GridPoint2 position, float movementSpeed);

    default List<TankModel> generateAITanks(int count, float movementSpeed) {
        List<TankModel> aiTanks = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            GridPoint2 position;
            boolean positionValid;

            do {
                position = new GridPoint2(
                    random.nextInt(getLevelWidth()),
                    random.nextInt(getLevelHeight())
                );

                positionValid = !position.equals(generatePlayerPosition());

                for (TankModel existingTank : aiTanks) {
                    if (position.equals(existingTank.getCoordinates())) {
                        positionValid = false;
                        break;
                    }
                }

            } while (!positionValid);

            aiTanks.add(new TankModel(position, movementSpeed));
        }

        return aiTanks;
    }

    default int getLevelWidth() {
        return 10;
    }

    default int getLevelHeight() {
        return 8;
    }
}