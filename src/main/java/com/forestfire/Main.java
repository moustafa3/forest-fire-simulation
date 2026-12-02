package com.forestfire;

import java.io.IOException;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {
        try {
            SimulationConfig config = new SimulationConfig(Path.of("config/simulation.properties"));

            Forest forest = config.createForest();
            FireSimulation simulation = new FireSimulation(config.getProbability());
            SimulationWindow window = new SimulationWindow(forest, simulation);
            window.setVisible(true);

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error:" + e.getMessage());
        }
    }
}