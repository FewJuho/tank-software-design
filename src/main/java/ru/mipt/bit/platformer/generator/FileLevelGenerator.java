package ru.mipt.bit.platformer.generator;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class FileLevelGenerator implements LevelGenerator {
    private final String levelFilePath;
    private final int levelWidth;
    private final int levelHeight;

    public FileLevelGenerator(String levelFilePath, int levelWidth, int levelHeight) {
        this.levelFilePath = levelFilePath;
        this.levelWidth = levelWidth;
        this.levelHeight = levelHeight;
    }

    @Override
    public GridPoint2 generatePlayerPosition() {
        List<String> levelData = readLevelFile();
        if (levelData.isEmpty())
            return new GridPoint2(1, 1);

        for (int y = 0; y < levelData.size(); y++) {
            String row = levelData.get(y);
            for (int x = 0; x < row.length(); x++) {
                if (row.charAt(x) == 'X')
                    return new GridPoint2(x, levelHeight - 1 - y);
            }
        }

        return new GridPoint2(1, 1);
    }

    @Override
    public List<TreeModel> generateObstacles() {
        List<TreeModel> obstacles = new ArrayList<>();
        List<String> levelData = readLevelFile();

        if (levelData.isEmpty())
            return obstacles;

        for (int y = 0; y < levelData.size(); y++) {
            String row = levelData.get(y);
            for (int x = 0; x < row.length(); x++) {
                if (row.charAt(x) == 'T') {
                    GridPoint2 position = new GridPoint2(x, levelHeight - 1 - y);
                    obstacles.add(new TreeModel(position));
                }
            }
        }

        return obstacles;
    }

    @Override
    public TankModel createPlayer(GridPoint2 position, float movementSpeed) {
        return new TankModel(position, movementSpeed);
    }

    private List<String> readLevelFile() {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
            new InputStreamReader(getClass().getClassLoader().getResourceAsStream(levelFilePath)))) {

            String line;
            while ((line = reader.readLine()) != null)
                lines.add(line);
        }
        catch (IOException e) {
            System.err.println("Error reading level file: " + levelFilePath);
            e.printStackTrace();
        }
        catch (NullPointerException e) {
            System.err.println("Level file not found: " + levelFilePath);
        }

        return lines;
    }
}