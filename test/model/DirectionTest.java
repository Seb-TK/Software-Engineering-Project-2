package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DirectionTest {

    @Test
    void oppositesPairUp() {
        assertEquals(Direction.DOWN, Direction.UP.opposite());
        assertEquals(Direction.UP, Direction.DOWN.opposite());
        assertEquals(Direction.RIGHT, Direction.LEFT.opposite());
        assertEquals(Direction.LEFT, Direction.RIGHT.opposite());
        assertEquals(Direction.NONE, Direction.NONE.opposite());
    }

    @Test
    void oppositeOfOppositeIsItself() {
        for (Direction d : Direction.values()) {
            assertEquals(d, d.opposite().opposite());
        }
    }

    @Test
    void stepValuesMatchScreenCoordinates() {
        assertEquals(0, Direction.UP.getXStep());
        assertEquals(-1, Direction.UP.getYStep());
        assertEquals(0, Direction.DOWN.getXStep());
        assertEquals(1, Direction.DOWN.getYStep());
        assertEquals(-1, Direction.LEFT.getXStep());
        assertEquals(0, Direction.LEFT.getYStep());
        assertEquals(1, Direction.RIGHT.getXStep());
        assertEquals(0, Direction.RIGHT.getYStep());
        assertEquals(0, Direction.NONE.getXStep());
        assertEquals(0, Direction.NONE.getYStep());
    }
}
