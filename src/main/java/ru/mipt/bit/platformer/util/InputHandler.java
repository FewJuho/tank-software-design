package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import static com.badlogic.gdx.Input.Keys.*;

public class InputHandler {
    private final Map<Integer, Consumer<Float>> keyHandlers = new HashMap<>();
    private final TankController tankController;
    private final TiledMapTileLayer groundLayer;

    public InputHandler(TankController tankController, TiledMapTileLayer groundLayer) {
        this.tankController = tankController;
        this.groundLayer = groundLayer;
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

        keyHandlers.put(SPACE, deltaTime -> tankController.shoot());
        keyHandlers.put(CONTROL_LEFT, deltaTime -> tankController.shoot());
    }

    public void handleInput(float deltaTime) {
        for (Map.Entry<Integer, Consumer<Float>> entry : keyHandlers.entrySet()) {
            if (Gdx.input.isKeyPressed(entry.getKey()))
                entry.getValue().accept(deltaTime);
        }
    }

    private void handleMovement(Direction direction) {
        if (tankController.isMovementComplete()) {
            GridPoint2 newPosition = direction.calculateNewPosition(tankController.getCoordinates());
            if (isPositionValid(newPosition))
                tankController.move(direction, groundLayer);
        }
    }

    private boolean isPositionValid(GridPoint2 position) {
        return position.x >= 0 && position.x < groundLayer.getWidth() &&
            position.y >= 0 && position.y < groundLayer.getHeight();
    }

    public void addKeyHandler(int keyCode, Consumer<Float> handler) {
        keyHandlers.put(keyCode, handler);
    }
}