package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.*;
import ru.mipt.bit.platformer.util.InputHandler;
import ru.mipt.bit.platformer.util.TankController;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {
    private static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;
    private Level level;

    private TankModel playerModel;

    private TankGraphics playerGraphics;
    private TreeGraphics obstacleGraphics;
    private TreeModel obstacleModel;

    private InputHandler inputHandler;

    @Override
    public void create() {
        batch = new SpriteBatch();
        level = new Level("level.tmx", batch);

        TankController playerController = new TankModel(new GridPoint2(1, 1), MOVEMENT_SPEED);
        GameEntity obstacleEntity = new TreeModel(new GridPoint2(1, 3));

        this.playerModel = (TankModel) playerController;
        this.obstacleModel = (TreeModel) obstacleEntity;

        playerGraphics = new TankGraphics("images/tank_blue.png", playerModel, level.getGroundLayer());
        obstacleGraphics = new TreeGraphics("images/greenTree.png", obstacleModel, level.getGroundLayer());

        inputHandler = new InputHandler(playerController, level.getGroundLayer());
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        float deltaTime = Gdx.graphics.getDeltaTime();

        inputHandler.handleInput(deltaTime);

        playerModel.update(deltaTime);
        obstacleModel.update(deltaTime);

        playerGraphics.updatePosition(level.getTileMovement());
        obstacleGraphics.updatePosition();

        updateBulletsGraphics();

        level.render();
        batch.begin();
        playerGraphics.render(batch);
        obstacleGraphics.render(batch);
        renderBullets(batch);
        batch.end();
    }

    private void updateBulletsGraphics() {
        for (BulletModel bulletModel : playerModel.getBullets()) {
            BulletGraphics bulletGraphics = getBulletGraphics(bulletModel);
            if (bulletGraphics != null)
                bulletGraphics.updatePosition();
        }
    }

    private void renderBullets(Batch batch) {
        for (BulletModel bulletModel : playerModel.getBullets()) {
            BulletGraphics bulletGraphics = getBulletGraphics(bulletModel);
            if (bulletGraphics != null)
                bulletGraphics.render(batch);
        }
    }

    private BulletGraphics getBulletGraphics(BulletModel bulletModel) {
        return new BulletGraphics("images/bullet_1.png", bulletModel, level.getGroundLayer());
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
        playerGraphics.dispose();
        obstacleGraphics.dispose();
        level.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}