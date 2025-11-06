package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public interface Renderable {
    TextureRegion getGraphics();

    void render(Batch batch);

    Rectangle getBounds();
}