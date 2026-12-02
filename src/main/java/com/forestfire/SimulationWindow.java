package com.forestfire;

import javax.swing.*;
import java.awt.*;

public class SimulationWindow extends JFrame {

    private Forest forest;
    private final FireSimulation simulation;
    private final JPanel grid;
    private final JButton nextButton = new JButton("Next step");
    private final JLabel stepLabel = new JLabel("Step 0", JLabel.CENTER);
    private int step = 0;

    public SimulationWindow(Forest forest, FireSimulation simulation) {
        this.forest = forest;
        this.simulation = simulation;

        setTitle("Forest fire simulation");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        grid = new JPanel(new GridLayout(forest.getHeight(), forest.getWidth(), 2, 2));

        add(stepLabel, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        add(nextButton, BorderLayout.SOUTH);

        nextButton.addActionListener(e -> nextStep());
        refreshGrid();
    }

    private void nextStep() {
        forest = simulation.nextStep(forest);
        step++;
        refreshGrid();
    }

    private void refreshGrid() {
        grid.removeAll();
        for (int row = 0; row < forest.getHeight(); row++) {
            for (int col = 0; col < forest.getWidth(); col++) {
                JPanel cell = new JPanel();
                CellState state = forest.getState(row, col);

                if (state == CellState.TREE) {
                    cell.setBackground(Color.GREEN);
                } else if (state == CellState.BURNING) {
                    cell.setBackground(Color.RED);
                } else {
                    cell.setBackground(Color.GRAY);
                }
                grid.add(cell);
            }
        }
        stepLabel.setText("Step " + step);

        if (!forest.hasBurningtree()) {
            stepLabel.setText("Step " + step + " - Simulation finished");
            nextButton.setEnabled(false);
        }

        grid.revalidate();
        grid.repaint();
    }
}