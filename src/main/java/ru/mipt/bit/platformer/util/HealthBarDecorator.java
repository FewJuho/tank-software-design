package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class HealthBarDecorator implements Renderable {
    private final Renderable wrapped;
    private final Healthable healthable;
    private final Rectangle healthBarBackground;
    private final Rectangle healthBarForeground;
    private static Texture whitePixelTexture;

    public HealthBarDecorator(Renderable wrapped, Healthable healthable) {
        this.wrapped = wrapped;
        this.healthable = healthable;
        this.healthBarBackground = new Rectangle();
        this.healthBarForeground = new Rectangle();

        if (whitePixelTexture == null) {
            com.badlogic.gdx.graphics.Pixmap pixmap = new com.badlogic.gdx.graphics.Pixmap(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
            pixmap.setColor(1, 1, 1, 1);
            pixmap.fill();
            whitePixelTexture = new Texture(pixmap);
            pixmap.dispose();
        }
    }

    @Override
    public void render(Batch batch) {
        wrapped.render(batch);

        com.badlogic.gdx.graphics.Color originalColor = new com.badlogic.gdx.graphics.Color(batch.getColor());

        Rectangle bounds = getBounds();

        float healthBarHeight = 8f;
        float healthBarWidth = bounds.width * 0.9f;
        float healthBarX = bounds.x + (bounds.width - healthBarWidth) / 2;
        float healthBarY = bounds.y + bounds.height + 5f;

        healthBarBackground.set(healthBarX, healthBarY, healthBarWidth, healthBarHeight);
        batch.setColor(0.3f, 0.3f, 0.3f, 1f);
        batch.draw(whitePixelTexture, healthBarBackground.x, healthBarBackground.y,
            healthBarBackground.width, healthBarBackground.height);

        float healthPercent = (float)healthable.getHealth() / healthable.getMaxHealth();
        healthBarForeground.set(healthBarX, healthBarY, healthBarWidth * healthPercent, healthBarHeight);

        if (healthPercent > 0.6f)
            batch.setColor(0, 1, 0, 1);
        else if (healthPercent > 0.3f)
            batch.setColor(1, 0.8f, 0, 1);
        else
            batch.setColor(1, 0, 0, 1);

        batch.draw(whitePixelTexture, healthBarForeground.x, healthBarForeground.y,
            healthBarForeground.width, healthBarForeground.height);

        batch.setColor(originalColor);
    }

    @Override
    public TextureRegion getGraphics() {
        return wrapped.getGraphics();
    }

    @Override
    public Rectangle getBounds() {
        return wrapped.getBounds();
    }

    public static void dispose() {
        if (whitePixelTexture != null) {
            whitePixelTexture.dispose();
            whitePixelTexture = null;
        }
    }
}