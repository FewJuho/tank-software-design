package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.GameDesktopLauncher;
import ru.mipt.bit.platformer.entities.TankModel;
import ru.mipt.bit.platformer.entities.TreeModel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import static com.badlogic.gdx.Input.Keys.*;

public class InputHandler {
    private final Map<Integer, Consumer<Float>> keyHandlers = new HashMap<>();
    private final TankController tankController;
    private final TiledMapTileLayer groundLayer;
    private final List<TreeModel> obstacles;
    private final OccupationManager occupationManager;
    private final GameDesktopLauncher game;

    private boolean lKeyWasPressed = false;

    public InputHandler(TankController tankController, TiledMapTileLayer groundLayer,
        List<TreeModel> obstacles, OccupationManager occupationManager, GameDesktopLauncher game) {
        this.tankController = tankController;
        this.groundLayer = groundLayer;
        this.obstacles = obstacles;
        this.occupationManager = occupationManager;
        this.game = game;
        setupKeyHandlers();
    }

    private void setupKeyHandlers() {
        keyHandlers.put(UP, deltaTime -> handleMovement(Direction.UP));
        keyHandlers.put(W, deltaTime -> handleMovement(Direction.UP));
        keyHandlers.put(LEFT, deltaTime -> handleMovement(Direction.LEFT));
        keyHandlers.put(A, deltaTime -> handleMovement(Direction.LEFT));
        keyHandlers.put(DOWN, deltaTime -> handleMovement(Direction.DOWN));
        keyHandlers.put(S, deltaTime -> handleMovement(Direction.DOWN));
        keyHandlers.put(RIGHT, deltaTime -> handleMovement(Direction.RIGHT));
        keyHandlers.put(D, deltaTime -> handleMovement(Direction.RIGHT));

        keyHandlers.put(SPACE, deltaTime -> {
            TankModel tankModel = (TankModel) tankController;
            new ShootCommand(tankModel, tankModel.getFacingDirection()).execute();
        });
        keyHandlers.put(CONTROL_LEFT, deltaTime -> {
            TankModel tankModel = (TankModel) tankController;
            new ShootCommand(tankModel, tankModel.getFacingDirection()).execute();
        });
    }

    public void handleInput(float deltaTime) {
        for (Map.Entry<Integer, Consumer<Float>> entry : keyHandlers.entrySet()) {
            if (Gdx.input.isKeyPressed(entry.getKey()))
                entry.getValue().accept(deltaTime);
        }

        boolean lKeyIsPressed = Gdx.input.isKeyPressed(L);
        if (lKeyIsPressed && !lKeyWasPressed)
            new ToggleHealthBarsCommand(game).execute();

        lKeyWasPressed = lKeyIsPressed;
    }

    private void handleMovement(Direction direction) {
        if (tankController.isMovementComplete()) {
            GridPoint2 newPosition = direction.calculateNewPosition(tankController.getCoordinates());
            if (isPositionValid(newPosition)) {
                TankModel tankModel = (TankModel)tankController;
                MoveCommand moveCommand = new MoveCommand(tankModel, direction, groundLayer, occupationManager);
                moveCommand.execute();
            }
        }
    }

    private boolean isPositionValid(GridPoint2 position) {
        if (position.x < 0 || position.x >= groundLayer.getWidth() ||
            position.y < 0 || position.y >= groundLayer.getHeight()) {
            return false;
        }

        for (TreeModel obstacle : obstacles) {
            if (obstacle.getCoordinates().equals(position)) {
                return false;
            }
        }

        if (occupationManager.isCellOccupiedByOtherTank(position, (TankModel)tankController))
            return false;

        return true;
    }

    public void addKeyHandler(int keyCode, Consumer<Float> handler) {
        keyHandlers.put(keyCode, handler);
    }
}