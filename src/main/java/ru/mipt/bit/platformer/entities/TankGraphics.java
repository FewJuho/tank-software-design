package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.util.Renderable;
import ru.mipt.bit.platformer.util.TileMovement;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createBoundingRectangle;
import static ru.mipt.bit.platformer.util.GdxGameUtils.drawTextureRegionUnscaled;
import static ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter;

@Component
@Scope("prototype")
public class TankGraphics implements Renderable {
    @Autowired
    private final Texture texture;

    @Autowired
    private final TextureRegion graphics;

    @Autowired
    private final Rectangle rectangle;

    @Autowired
    private final TankModel model;

    @Autowired
    public TankGraphics(String texturePath, TankModel model, TiledMapTileLayer groundLayer) {
        this.texture = new Texture(texturePath);
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
        this.model = model;

        moveRectangleAtTileCenter(groundLayer, rectangle, model.getCoordinates());
    }

    public void updatePosition(TileMovement tileMovement) {
        tileMovement.moveRectangleBetweenTileCenters(rectangle,
            model.getCoordinates(), model.getDestinationCoordinates(), model.getMovementProgress());
    }

    @Override
    public void render(Batch batch) {
        drawTextureRegionUnscaled(batch, graphics, rectangle, model.getFacingDirection().getRotation());
    }

    @Override
    public TextureRegion getGraphics() {
        return graphics;
    }

    @Override
    public Rectangle getBounds() {
        return rectangle;
    }

    public void dispose() {
        texture.dispose();
    }
}