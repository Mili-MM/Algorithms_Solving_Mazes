package algorithms;

import model.Cell;
import model.Maze;
import view.Mainframe;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Dfs implements Algorithm {
    private Maze maze;
    Stack<Cell> stack = new Stack<>();

    private int numberOfSteps=0;
    private int length=0;

    public Dfs(Maze maze) {
        this.maze = maze;
        stack.push(maze.start);
        maze.start.visited = true;
    }

    @Override
    public boolean step() {

        if (stack.isEmpty()) {
            System.out.println("NIJE MOGUCE NACI RESENJE KORISTECI DFS - ALGORITAM");
            return false;
        }

        Cell current = stack.pop();
        numberOfSteps++;

        if (current == maze.end) {
                path(current);
                Mainframe.getInstance().updateMazePanel();
            System.out.println("PRONADJENO RESENJE KORISTECI DFS - ALGORITAM");
            Mainframe.getInstance().getTextPanel().getTextDfs().setText("DFS -> Steps: " + numberOfSteps + "  Path: " + length);
            return false;
            }

            List<Cell> neighbors = getNeighbors(current);
            for (Cell n : neighbors) {
                if (!n.visited && !n.wall) {
                    n.visited = true;
                    n.parent = current;
                    stack.push(n);
                }
            }
        Mainframe.getInstance().updateMazePanel();
        return true;
    }

        private List<Cell> getNeighbors (Cell current){
            List<Cell> lista = new ArrayList<>();
            int i = current.row;
            int j = current.col;
            if (i + 1 < maze.rows) {
                lista.add(maze.grid[i + 1][j]);
            }
            if (i - 1 >= 0) {
                lista.add(maze.grid[i - 1][j]);
            }
            if (j + 1 < maze.cols) {
                lista.add(maze.grid[i][j + 1]);
            }
            if (j - 1 >= 0) {
                lista.add(maze.grid[i][j - 1]);
            }

            return lista;
        }



        private void path (Cell c){
            if (c.parent == null) return;
            length++;
            c.path = true;
            path(c.parent);
        }



}

