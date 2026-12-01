package com.forestfire;

import com.sun.source.tree.ReturnTree;
import java.util.Objects;

public class Forest {
    private final CellState[][] grid;
    public Forest(int height, int width){
        if(height<=0 || width <= 0){
            throw new IllegalArgumentException("Invalide forest dimensions");
        }
        grid = new CellState[height][width];
        for (int row =0; row < height; row++){
            for (int col=0; col < width; col++){
                grid[row][col] = CellState.TREE;
            }
        }
    }
    public CellState getState(int row, int col){
        return grid[row][col];
    }
    public void setState(int row, int col, CellState state){
        grid[row][col] = Objects.requireNonNull(state);
    }

    public int getHeight() {
        return grid.length;
    }
    public int getWidth() {
        return grid[0].length;
    }
    public boolean hasBurningtree() {
        for (int row = 0; row < getHeight(); row++) {
            for (int col = 0; col < getWidth(); col++) {
                if (grid[row][col] == CellState.BURNING) {
                    return true;
                }
            }
        }
        return false;}
}
