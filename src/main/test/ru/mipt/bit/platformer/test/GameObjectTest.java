package ru.mipt.bit.platformer.test;// ru.mipt.bit.platformer.test.GameObjectTest.java

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import ru.mipt.bit.platformer.util.GameObject;

public class GameObjectTest {

    private static class TestGameObject extends GameObject {
        public TestGameObject(GridPoint2 position) {
            super(position);
        }

        @Override
        public void update(float deltaTime) {
        }
    }

    private TestGameObject gameObject;

    @Before
    public void setUp() {
        gameObject = new TestGameObject(new GridPoint2(3, 4));
    }

    @Test
    public void testInitialization() {
        assertEquals(new GridPoint2(3, 4), gameObject.getCoordinates());
        assertNotNull(gameObject.getBounds());
    }

    @Test
    public void testBoundsInitialization() {
        assertNotNull(gameObject.getBounds());
        assertEquals(0f, gameObject.getBounds().x, 0.001);
        assertEquals(0f, gameObject.getBounds().y, 0.001);
        assertEquals(0f, gameObject.getBounds().width, 0.001);
        assertEquals(0f, gameObject.getBounds().height, 0.001);
    }
}