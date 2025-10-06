package ru.mipt.bit.platformer.test;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import ru.mipt.bit.platformer.util.Direction;

import static org.junit.Assert.*;

public class DirectionTest {

    @Test
    public void testGetVector() {
        assertEquals(new GridPoint2(0, 1), Direction.UP.getVector());
        assertEquals(new GridPoint2(0, -1), Direction.DOWN.getVector());
        assertEquals(new GridPoint2(-1, 0), Direction.LEFT.getVector());
        assertEquals(new GridPoint2(1, 0), Direction.RIGHT.getVector());
    }

    @Test
    public void testGetRotation() {
        assertEquals(90f, Direction.UP.getRotation(), 0.001);
        assertEquals(-90f, Direction.DOWN.getRotation(), 0.001);
        assertEquals(-180f, Direction.LEFT.getRotation(), 0.001);
        assertEquals(0f, Direction.RIGHT.getRotation(), 0.001);
    }

    @Test
    public void testCalculateNewPosition() {
        GridPoint2 start = new GridPoint2(5, 5);

        assertEquals(new GridPoint2(5, 6), Direction.UP.calculateNewPosition(start));
        assertEquals(new GridPoint2(5, 4), Direction.DOWN.calculateNewPosition(start));
        assertEquals(new GridPoint2(4, 5), Direction.LEFT.calculateNewPosition(start));
        assertEquals(new GridPoint2(6, 5), Direction.RIGHT.calculateNewPosition(start));
    }

    @Test
    public void testFromRotation() {
        assertEquals(Direction.UP, Direction.fromRotation(90f));
        assertEquals(Direction.DOWN, Direction.fromRotation(-90f));
        assertEquals(Direction.LEFT, Direction.fromRotation(-180f));
        assertEquals(Direction.RIGHT, Direction.fromRotation(0f));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFromRotationWithInvalidValue() {
        Direction.fromRotation(999f);
    }
}