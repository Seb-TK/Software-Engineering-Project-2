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
        assertEquals(0, Direction.UP.getDx());
        assertEquals(-1, Direction.UP.getDy());
        assertEquals(0, Direction.DOWN.getDx());
        assertEquals(1, Direction.DOWN.getDy());
        assertEquals(-1, Direction.LEFT.getDx());
        assertEquals(0, Direction.LEFT.getDy());
        assertEquals(1, Direction.RIGHT.getDx());
        assertEquals(0, Direction.RIGHT.getDy());
        assertEquals(0, Direction.NONE.getDx());
        assertEquals(0, Direction.NONE.getDy());
    }
}
