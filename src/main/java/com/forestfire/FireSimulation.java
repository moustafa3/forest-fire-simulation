package com.forestfire;
import java.util.Random;

public class FireSimulation {

    private final double probability;
    private final Random random = new Random();
    public Forest nextStep(Forest current){
        Forest next = new Forest(current.getHeight(),current.getWidth());
        for (int row =0;row<current.getHeight();row++){
            for (int col=0 ;col<current.getWidth();col++){
                CellState state = current.getState(row, col);

                if (state == CellState.BURNING){
                    next.setState(row, col, CellState.ASH);
                    trySpread(current, next, row - 1, col);
                    trySpread(current, next, row + 1, col);
                    trySpread(current, next, row, col - 1);
                    trySpread(current, next, row, col + 1);

                }else if (state ==CellState.ASH) {
                    next.setState(row,col,CellState.ASH);
                }
            }
        }
        return next;
    }

    public FireSimulation(double probability){
        if(Double.isNaN(probability) || probability <0 || probability >1){
            throw new IllegalArgumentException("not valid propagation probability");
        }
        this.probability = probability;
    }

    private void trySpread(Forest current, Forest next, int row, int col) {
        if (row < 0 || row >= current.getHeight() || col < 0 || col >= current.getWidth()) {
            return;
        }
        if (current.getState(row, col) == CellState.TREE && random.nextDouble() < probability) {
            next.setState(row, col, CellState.BURNING);
        }
    }
}
