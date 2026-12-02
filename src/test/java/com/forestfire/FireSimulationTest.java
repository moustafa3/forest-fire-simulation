package com.forestfire;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FireSimulationTest {
    @Test
    void notSpreadWhenProbabilityIsZero() {
        Forest forest = new Forest(1, 3);
        forest.setState(0, 1, CellState.BURNING);

        FireSimulation simulation = new FireSimulation(0);
        Forest next = simulation.nextStep(forest);

        assertEquals(CellState.TREE, next.getState(0, 0));
        assertEquals(CellState.ASH, next.getState(0, 1));
        assertEquals(CellState.TREE, next.getState(0, 2));}

    @Test
    void spreadToAdjacentCells() {
        Forest forest = new Forest(3, 4);
        forest.setState(1, 1, CellState.BURNING);

        FireSimulation simulation = new FireSimulation(1);
        Forest next = simulation.nextStep(forest);

        assertEquals(CellState.ASH, next.getState(1, 1));

        assertEquals(CellState.BURNING, next.getState(0, 1));
        assertEquals(CellState.BURNING, next.getState(2, 1));
        assertEquals(CellState.BURNING, next.getState(1, 0));
        assertEquals(CellState.BURNING, next.getState(1, 2));

        assertEquals(CellState.TREE, next.getState(0, 0));
        assertEquals(CellState.TREE, next.getState(0, 2));
        assertEquals(CellState.TREE, next.getState(2, 0));
        assertEquals(CellState.TREE, next.getState(2, 2));
    }

    @Test
    void spreadOnlyOneCellPerStep() {
        Forest forest = new Forest(1, 3);
        forest.setState(0, 0, CellState.BURNING);

        FireSimulation simulation = new FireSimulation(1);
        Forest next = simulation.nextStep(forest);

        assertEquals(CellState.ASH, next.getState(0, 0));
        assertEquals(CellState.BURNING, next.getState(0, 1));
        assertEquals(CellState.TREE, next.getState(0, 2));

        assertEquals(CellState.BURNING, forest.getState(0, 0));
        assertEquals(CellState.TREE, forest.getState(0, 1));
    }

    @Test
    void notSpreadToAsh() {
        Forest forest = new Forest(1, 3);
        forest.setState(0, 0, CellState.ASH);
        forest.setState(0, 1, CellState.BURNING);

        FireSimulation simulation = new FireSimulation(1);
        Forest next = simulation.nextStep(forest);

        assertEquals(CellState.ASH, next.getState(0, 0));
        assertEquals(CellState.ASH, next.getState(0, 1));
        assertEquals(CellState.BURNING, next.getState(0, 2));
    }

    @Test
    void rejectInvalidProbability() {
        assertThrows(IllegalArgumentException.class,
                () -> new FireSimulation(-0.1));

        assertThrows(IllegalArgumentException.class,
                () -> new FireSimulation(1.1));

        assertThrows(IllegalArgumentException.class,
                () -> new FireSimulation(Double.NaN));}

    @Test
    void simulationStopsWhenNoFireRemains() {
        Forest forest = new Forest(1, 3);
        forest.setState(0, 0, CellState.BURNING);

        FireSimulation simulation = new FireSimulation(1);

        forest = simulation.nextStep(forest);
        assertTrue(forest.hasBurningtree());

        forest = simulation.nextStep(forest);
        assertTrue(forest.hasBurningtree());

        forest = simulation.nextStep(forest);
        assertFalse(forest.hasBurningtree());

        assertEquals(CellState.ASH, forest.getState(0, 0));
        assertEquals(CellState.ASH, forest.getState(0, 1));
        assertEquals(CellState.ASH, forest.getState(0, 2));
    }
}