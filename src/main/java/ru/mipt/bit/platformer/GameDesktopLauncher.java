package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.Bullet;
import ru.mipt.bit.platformer.entities.InputHandler;
import ru.mipt.bit.platformer.entities.Level;
import ru.mipt.bit.platformer.entities.Tank;
import ru.mipt.bit.platformer.entities.Tree;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static ru.mipt.bit.platformer.util.GdxGameUtils.drawTextureRegionUnscaled;

public class GameDesktopLauncher implements ApplicationListener {
    private static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;
    private Level level;
    private Tank player;
    private Tree obstacle;
    private InputHandler inputHandler;

    @Override
    public void create() {
        batch = new SpriteBatch();
        level = new Level("level.tmx", batch);

        player = new Tank("images/tank_blue.png", new GridPoint2(1, 1), level.getGroundLayer());
        obstacle = new Tree("images/greenTree.png", new GridPoint2(1, 3), level.getGroundLayer());

        inputHandler = new InputHandler(player, obstacle);
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        float deltaTime = Gdx.graphics.getDeltaTime();

        inputHandler.handleInput();

        player.updatePosition(level.getTileMovement());
        player.updateMovementProgress(deltaTime, MOVEMENT_SPEED);

        player.updateBullets(deltaTime, level.getGroundLayer(), level.getTileMovement()); // Измените вызов

        level.render();

        batch.begin();
        drawTextureRegionUnscaled(batch, player.getGraphics(), player.getRectangle(), player.getRotation());

        for (Bullet bullet : player.getBullets())
            drawTextureRegionUnscaled(batch, bullet.getGraphics(), bullet.getRectangle(), bullet.getRotation());

        drawTextureRegionUnscaled(batch, obstacle.getGraphics(), obstacle.getRectangle(), 0f);
        batch.end();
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
        obstacle.dispose();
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