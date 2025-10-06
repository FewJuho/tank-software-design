package ru.mipt.bit.platformer.test;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import ru.mipt.bit.platformer.util.GdxGameUtils;

import static org.junit.Assert.*;

public class GdxGameUtilsTest {

    @Test
    public void testIncrementedY() {
        GridPoint2 point = new GridPoint2(2, 3);
        GridPoint2 result = GdxGameUtils.incrementedY(point);
        assertEquals(new GridPoint2(2, 4), result);
        assertEquals(new GridPoint2(2, 3), point);
    }

    @Test
    public void testDecrementedX() {
        GridPoint2 point = new GridPoint2(2, 3);
        GridPoint2 result = GdxGameUtils.decrementedX(point);
        assertEquals(new GridPoint2(1, 3), result);
        assertEquals(new GridPoint2(2, 3), point);
    }

    @Test
    public void testDecrementedY() {
        GridPoint2 point = new GridPoint2(2, 3);
        GridPoint2 result = GdxGameUtils.decrementedY(point);
        assertEquals(new GridPoint2(2, 2), result);
        assertEquals(new GridPoint2(2, 3), point);
    }

    @Test
    public void testIncrementedX() {
        GridPoint2 point = new GridPoint2(2, 3);
        GridPoint2 result = GdxGameUtils.incrementedX(point);
        assertEquals(new GridPoint2(3, 3), result);
        assertEquals(new GridPoint2(2, 3), point);
    }

    @Test
    public void testContinueProgress() {
        assertEquals(0.5f, GdxGameUtils.continueProgress(0.3f, 0.2f, 1.0f), 0.001);

        assertEquals(1.0f, GdxGameUtils.continueProgress(0.9f, 0.2f, 0.1f), 0.001);

        assertEquals(0.0f, GdxGameUtils.continueProgress(-0.1f, 0.1f, 1.0f), 0.001);

        assertEquals(0.3f, GdxGameUtils.continueProgress(0.3f, 0.2f, 0.0f), 0.001);
    }
}