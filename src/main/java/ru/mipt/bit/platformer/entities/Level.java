package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.generator.DefaultLevelGenerator;
import ru.mipt.bit.platformer.generator.LevelGenerator;
import ru.mipt.bit.platformer.util.TileMovement;

import java.util.List;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createSingleLayerMapRenderer;
import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

@Component
public class Level {
    @Autowired
    private final TiledMap map;

    @Autowired
    private final MapRenderer mapRenderer;

    @Autowired
    private final TiledMapTileLayer groundLayer;

    @Autowired
    private final TileMovement tileMovement;

    @Autowired
    private final LevelGenerator generator;

    @Autowired
    public Level(String mapFilePath, Batch batch, LevelGenerator generator) {
        this.map = new TmxMapLoader().load(mapFilePath);
        this.mapRenderer = createSingleLayerMapRenderer(map, batch);
        this.groundLayer = getSingleLayer(map);
        this.tileMovement = new TileMovement(groundLayer, Interpolation.smooth);
        this.generator = generator;
    }

    public Level(String mapFilePath, Batch batch) {
        this(mapFilePath, batch, new DefaultLevelGenerator());
    }

    public List<TankModel> generateTanks(int count, float movementSpeed) {
        return generator.generateAITanks(count, movementSpeed);
    }

    public GridPoint2 generatePlayerPosition() {
        return generator.generatePlayerPosition();
    }

    public List<TreeModel> generateObstacles() {
        return generator.generateObstacles();
    }

    public TankModel createPlayer(GridPoint2 position, float movementSpeed) {
        return generator.createPlayer(position, movementSpeed);
    }

    public void render() {
        mapRenderer.render();
    }

    public TiledMapTileLayer getGroundLayer() {
        return groundLayer;
    }

    public TileMovement getTileMovement() {
        return tileMovement;
    }

    public void dispose() {
        map.dispose();
    }
}