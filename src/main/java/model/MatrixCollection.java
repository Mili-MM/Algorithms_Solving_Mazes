package model;

import view.MazePanel;

public class MatrixCollection {

    public MatrixCollection() {
    }

    public Maze makeMaze1(){
        int[][] matrix1 = {
                {0,3,0,0,1},
                {0,1,0,0,0},
                {0,1,1,1,0},
                {0,1,4,0,0},
                {0,1,0,1,1}
        };
        Maze maze = new Maze(5,5,matrix1);
        return maze;
    }

    public Maze makeMaze2(){
        int[][] matrix2 = {
                {0,0,0,0,1,0,0},
                {0,1,0,0,0,0,0},
                {0,0,1,0,3,0,0},
                {0,1,0,0,1,1,0},
                {0,1,0,1,4,1,0},
                {0,0,1,1,0,0,0},
        };
        Maze maze = new Maze(6,7,matrix2);
        return maze;
    }

    public Maze makeMaze3(){
        int[][] matrix3 = {
                {0,0,0,3,1,0,0,0},
                {0,1,0,0,0,0,0,0},
                {0,0,1,0,1,0,0,0},
                {0,1,0,0,1,1,0,0},
                {0,1,0,0,0,1,0,0},
                {0,0,0,0,4,0,0,0},
                {0,0,1,1,0,0,0,0},

        };
        Maze maze = new Maze(7,8,matrix3);
        return maze;
    }

    public Maze makeMaze4(){
        int[][] matrix4 = {
                {0,0,0,3,1,0,0,0,0,0},
                {0,1,0,0,0,0,0,0,0,0},
                {0,0,1,0,1,0,0,0,0,0},
                {0,1,0,0,1,1,0,0,0,0},
                {0,1,0,1,1,1,0,0,0,0},
                {0,0,0,1,4,0,1,0,0,0},
                {0,0,1,1,0,0,1,0,1,0},
                {0,0,1,1,0,0,1,0,1,0},
                {0,0,1,1,0,0,0,0,1,0}

        };
        Maze maze = new Maze(9,10,matrix4);
        return maze;
    }

}
