package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.*;
import ru.mipt.bit.platformer.generator.FileLevelGenerator;
import ru.mipt.bit.platformer.util.Command;
import ru.mipt.bit.platformer.util.HealthBarDecorator;
import ru.mipt.bit.platformer.util.InputHandler;
import ru.mipt.bit.platformer.util.OccupationManager;
import ru.mipt.bit.platformer.util.TankAI;
import ru.mipt.bit.platformer.util.TankController;

import java.util.ArrayList;
import java.util.List;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {
    private static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;
    private Level level;
    private OccupationManager occupationManager;

    private TankModel playerModel;
    private List<TankModel> aiTanks;
    private List<TankAI> aiControllers;
    private List<TankGraphics> aiTanksGraphics;
    private List<TreeModel> obstacleModels;
    private List<TreeGraphics> obstacleGraphics;

    private TankGraphics playerGraphics;
    private InputHandler inputHandler;

    private boolean showHealthBars = false;
    private HealthBarDecorator playerHealthDecorator;
    private List<HealthBarDecorator> aiHealthDecorators;

    @Override
    public void create() {
        batch = new SpriteBatch();
        level = new Level("level.tmx", batch,
            new FileLevelGenerator("levels/level1.lvl", 10, 8));

        occupationManager = new OccupationManager();

        GridPoint2 playerPosition = level.generatePlayerPosition();
        List<TreeModel> generatedObstacles = level.generateObstacles();

        TankController playerController = level.createPlayer(playerPosition, MOVEMENT_SPEED);
        this.playerModel = (TankModel)playerController;

        this.aiTanks = level.generateTanks(3, MOVEMENT_SPEED);

        occupationManager.occupyCell(playerModel.getCoordinates(), playerModel);
        for (TankModel aiTank : aiTanks)
            occupationManager.occupyCell(aiTank.getCoordinates(), aiTank);

        playerGraphics = new TankGraphics("images/tank_blue.png", playerModel, level.getGroundLayer());

        this.playerHealthDecorator = new HealthBarDecorator(playerGraphics, playerModel);

        this.aiTanksGraphics = new ArrayList<>();
        this.aiHealthDecorators = new ArrayList<>();

        for (TankModel aiTank : aiTanks) {
            TankGraphics aiTankGraphic = new TankGraphics("images/tank_red.png", aiTank, level.getGroundLayer());
            aiTanksGraphics.add(aiTankGraphic);
            aiHealthDecorators.add(new HealthBarDecorator(aiTankGraphic, aiTank));
        }

        this.obstacleModels = new ArrayList<>();
        this.obstacleGraphics = new ArrayList<>();
        for (TreeModel obstacleModel : generatedObstacles) {
            TreeGraphics obstacleGraphic = new TreeGraphics("images/greenTree.png", obstacleModel, level.getGroundLayer());
            obstacleModels.add(obstacleModel);
            obstacleGraphics.add(obstacleGraphic);
        }

        this.aiControllers = new ArrayList<>();
        for (TankModel aiTank : aiTanks)
            aiControllers.add(new TankAI(aiTank, level.getGroundLayer(), occupationManager));

        inputHandler = new InputHandler(playerController, level.getGroundLayer(), obstacleModels, occupationManager, this);
    }

    public void toggleHealthBars() {
        showHealthBars = !showHealthBars;
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        float deltaTime = Gdx.graphics.getDeltaTime();

        inputHandler.handleInput(deltaTime);

        for (TankAI aiController : aiControllers) {
            Command command = aiController.generateCommand(deltaTime);
            if (command != null)
                command.execute();
        }

        playerModel.update(deltaTime);
        for (TankModel aiTank : aiTanks)
            aiTank.update(deltaTime);

        for (TreeModel obstacleModel : obstacleModels)
            obstacleModel.update(deltaTime);

        playerGraphics.updatePosition(level.getTileMovement());
        for (TankGraphics aiTankGraphic : aiTanksGraphics)
            aiTankGraphic.updatePosition(level.getTileMovement());

        for (TreeGraphics obstacleGraphic : obstacleGraphics)
            obstacleGraphic.updatePosition();

        updateBulletsGraphics();

        level.render();
        batch.begin();

        if (showHealthBars) {
            playerHealthDecorator.render(batch);
            for (HealthBarDecorator aiHealthDecorator : aiHealthDecorators)
                aiHealthDecorator.render(batch);
        } else {
            playerGraphics.render(batch);
            for (TankGraphics aiTankGraphic : aiTanksGraphics)
                aiTankGraphic.render(batch);
        }

        for (TreeGraphics obstacleGraphic : obstacleGraphics)
            obstacleGraphic.render(batch);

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
        for (TreeGraphics obstacleGraphic : obstacleGraphics)
            obstacleGraphic.dispose();

        HealthBarDecorator.dispose();

        level.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}