package model;

import java.util.List;

public class Maze {
    public int rows, cols;
    public Cell[][] grid;
    public Cell start, end;

    public Maze(int r, int c, int[][] matrix) {
        rows = r;
        cols = c;
        grid = new Cell[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                grid[i][j] = new Cell(i, j);
                switch (matrix[i][j]){
                    case 1:
                        grid[i][j].wall = true;
                        break;
                    case 2:
                        grid[i][j].path = true;
                        break;
                    case 3:
                        start = grid[i][j];
                        grid[i][j].start = true;
                        grid[i][j].visited = true;
                        break;
                    case 4:
                        end = grid[i][j];
                        grid[i][j].end = true;
                        break;
                    default: break;
                }
            }
        }
    }

    public void buildMaze(int[][] matrix){

    }

    public int getCols(){
        return cols;
    }

    public int getRows(){
        return rows;
    }

    public Cell getCell(int row, int col)
    {
        return grid[row][col];
    }
}
