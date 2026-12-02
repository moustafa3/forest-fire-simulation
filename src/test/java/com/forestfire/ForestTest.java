package com.forestfire;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ForestTest{
    @Test
    void initializeAllCellsAsTrees(){
        Forest forest = new Forest(3,4);
        for (int row =0; row<3;row++){
            for (int col=0; col < 4 ; col++){
                assertEquals(CellState.TREE, forest.getState(row, col));
            }
        }
    }
    @Test
    void changeCellState() {
        Forest forest = new Forest(3, 4);
        forest.setState(1, 2, CellState.BURNING);
        assertEquals(CellState.BURNING, forest.getState(1, 2));
        assertEquals(CellState.TREE, forest.getState(1, 3));
    }
    @Test
    void rejectInvalidDimensions() {
        assertThrows(IllegalArgumentException.class,
                () -> new Forest(0, 4));
        assertThrows(IllegalArgumentException.class,
                () -> new Forest(3, -1));
    }
    @Test
    void rejectNullState() {
        Forest forest = new Forest(3, 4);
        assertThrows(NullPointerException.class,
                () -> forest.setState(1, 2, null));
    }
    @Test
    void hasBurningTrees() {
        Forest forest = new Forest(2, 3);

        assertFalse(forest.hasBurningtree());

        forest.setState(1, 2, CellState.BURNING);
        assertTrue(forest.hasBurningtree());

        forest.setState(1, 2, CellState.ASH);
        assertFalse(forest.hasBurningtree());
    }
}