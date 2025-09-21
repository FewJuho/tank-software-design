package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.entities.Tank;
import ru.mipt.bit.platformer.entities.Tree;
import ru.mipt.bit.platformer.util.TileMovement;

import static com.badlogic.gdx.Input.Keys.*;
import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static com.badlogic.gdx.math.MathUtils.isEqual;
import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class GameDesktopLauncher implements ApplicationListener {
    private static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;
    private TiledMap level;
    private MapRenderer levelRenderer;
    private TileMovement tileMovement;
    private TiledMapTileLayer groundLayer;

    private Tank player;
    private Tree treeObstacle;

    @Override
    public void create() {
        batch = new SpriteBatch();
        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
        groundLayer = getSingleLayer(level);
        tileMovement = new TileMovement(groundLayer, Interpolation.smooth);

        player = new Tank("images/tank_blue.png", new GridPoint2(1, 1));
        treeObstacle = new Tree("images/greenTree.png", new GridPoint2(1, 3), groundLayer, tileMovement);
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        float deltaTime = Gdx.graphics.getDeltaTime();

        handleInput();

        player.updatePosition(tileMovement);
        player.updateMovementProgress(deltaTime, MOVEMENT_SPEED);

        levelRenderer.render();
        batch.begin();
        drawTextureRegionUnscaled(batch, player.getGraphics(), player.getRectangle(), player.getRotation());
        drawTextureRegionUnscaled(batch, treeObstacle.getGraphics(), treeObstacle.getRectangle(), 0f);
        batch.end();
    }

    private void handleInput() {
        if (Gdx.input.isKeyPressed(UP) || Gdx.input.isKeyPressed(W)) {
            if (isEqual(player.getMovementProgress(), 1f)) {
                GridPoint2 newPosition = incrementedY(player.getCoordinates());
                if (!treeObstacle.getCoordinates().equals(newPosition)) {
                    player.moveTo(newPosition, 90f);
                } else {
                    player.setRotation(90f);
                }
            }
        }
        if (Gdx.input.isKeyPressed(LEFT) || Gdx.input.isKeyPressed(A)) {
            if (isEqual(player.getMovementProgress(), 1f)) {
                GridPoint2 newPosition = decrementedX(player.getCoordinates());
                if (!treeObstacle.getCoordinates().equals(newPosition)) {
                    player.moveTo(newPosition, -180f);
                } else {
                    player.setRotation(-180f);
                }
            }
        }
        if (Gdx.input.isKeyPressed(DOWN) || Gdx.input.isKeyPressed(S)) {
            if (isEqual(player.getMovementProgress(), 1f)) {
                GridPoint2 newPosition = decrementedY(player.getCoordinates());
                if (!treeObstacle.getCoordinates().equals(newPosition)) {
                    player.moveTo(newPosition, -90f);
                } else {
                    player.setRotation(-90f);
                }
            }
        }
        if (Gdx.input.isKeyPressed(RIGHT) || Gdx.input.isKeyPressed(D)) {
            if (isEqual(player.getMovementProgress(), 1f)) {
                GridPoint2 newPosition = incrementedX(player.getCoordinates());
                if (!treeObstacle.getCoordinates().equals(newPosition)) {
                    player.moveTo(newPosition, 0f);
                } else {
                    player.setRotation(0f);
                }
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        // do not react to window resizing
    }

    @Override
    public void pause() {
        // game doesn't get paused
    }

    @Override
    public void resume() {
        // game doesn't get paused
    }

    @Override
    public void dispose() {
        player.dispose();
        treeObstacle.dispose();
        level.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
