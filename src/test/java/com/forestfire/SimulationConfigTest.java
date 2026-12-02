package com.forestfire;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class SimulationConfigTest {
    @TempDir
    Path tempDir;
    @Test
    void loadConfiguration() throws IOException {
        Path path = writeConfig("""
                height=3
                width=4
                probability=0.5
                initialFires=0,1;2,3
                """);
        SimulationConfig config = new SimulationConfig(path);
        Forest forest = config.createForest();

        assertEquals(3, forest.getHeight());
        assertEquals(4, forest.getWidth());
        assertEquals(0.5, config.getProbability());

        assertEquals(CellState.BURNING, forest.getState(0, 1));
        assertEquals(CellState.BURNING, forest.getState(2, 3));
        assertEquals(CellState.TREE, forest.getState(0, 0));
    }

    @Test
    void rejectMissingProperty() throws IOException {
        Path path = writeConfig("""
                height=3
                width=4
                probability=0.5
                """);

        assertThrows(IllegalArgumentException.class,
                () -> new SimulationConfig(path));
    }

    @Test
    void rejectInvalidPosition() throws IOException {
        Path path = writeConfig("""
                height=3
                width=4
                probability=0.5
                initialFires=5,2
                """);

        SimulationConfig config = new SimulationConfig(path);

        assertThrows(IllegalArgumentException.class,
                () -> config.createForest());
    }

    private Path writeConfig(String content) throws IOException {
        Path path = tempDir.resolve("simulation.properties");
        Files.writeString(path, content);
        return path;
    }
}