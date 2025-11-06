package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.Renderable;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createBoundingRectangle;
import static ru.mipt.bit.platformer.util.GdxGameUtils.drawTextureRegionUnscaled;
import static ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter;

public class BulletGraphics implements Renderable {
    private final Texture texture;
    private final TextureRegion graphics;
    private final Rectangle rectangle;
    private final BulletModel model;
    private final TiledMapTileLayer groundLayer;

    public BulletGraphics(String texturePath, BulletModel model, TiledMapTileLayer groundLayer) {
        this.texture = new Texture(texturePath);
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
        this.model = model;
        this.groundLayer = groundLayer;

        moveRectangleAtTileCenter(groundLayer, rectangle, model.getCoordinates());
    }

    public void updatePosition() {
        moveRectangleAtTileCenter(groundLayer, rectangle, model.getCoordinates());
    }

    @Override
    public void render(Batch batch) {
        if (model.isActive())
            drawTextureRegionUnscaled(batch, graphics, rectangle, model.getDirection().getRotation());
    }

    @Override public Rectangle getBounds() {
        return rectangle;
    }

    @Override
    public TextureRegion getGraphics() {
        return graphics;
    }

    public void dispose() {
        texture.dispose();
    }
}