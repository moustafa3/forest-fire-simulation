package com.forestfire;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class SimulationConfig {
    private final int height;
    private final int width;
    private final double probability;
    private final String initialFires;
    public SimulationConfig(Path path) throws IOException {
        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            properties.load(reader);
        }
        height = Integer.parseInt(getRequiredProperty(properties, "height"));
        width = Integer.parseInt(getRequiredProperty(properties, "width"));
        probability = Double.parseDouble(getRequiredProperty(properties, "probability"));
        initialFires = getRequiredProperty(properties, "initialFires");}

    private String getRequiredProperty(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing property: " + key);
        }
        return value.trim(); }

    public double getProbability() {
        return probability;
    }

    public Forest createForest() {
        Forest forest = new Forest(height, width);
        for (String position : initialFires.split(";", -1)) {
            String[] coordinates = position.split(",", -1);
            if (coordinates.length != 2) {
                throw new IllegalArgumentException("Invalid position: " + position);
            }
            int row = Integer.parseInt(coordinates[0].trim());
            int col = Integer.parseInt(coordinates[1].trim());
            if (row < 0 || row >= height || col < 0 || col >= width) {
                throw new IllegalArgumentException("Position outside the forest: " + position);
            }
            forest.setState(row, col, CellState.BURNING);
        }
        return forest;}
}
