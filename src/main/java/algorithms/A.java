package algorithms;

import model.Cell;
import model.Maze;
import view.Mainframe;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class A implements Algorithm{

        private Maze maze;
        private PriorityQueue<Cell> openSet = new PriorityQueue<>();
        private boolean finished = false;

        private int numberOfSteps=0;
        private int length=0;

        public A(Maze maze) {
            this.maze = maze;

            Cell start = maze.start;
            start.g = 0;
            start.h = heuristic(start, maze.end);
            start.f = start.g + start.h;

            openSet.add(start);
        }

        @Override
        public boolean step() {
            if (openSet.isEmpty() || finished) {
                System.out.println("NIJE MOGUCE NACI RESENJE KORISTECI A* - ALGORITAM");
                return false;
            }

            Cell current = openSet.poll();
            current.visited = true;
            numberOfSteps++;

            if (current == maze.end) {
                finished = true;
                path(current);
                Mainframe.getInstance().updateMazePanel();
                System.out.println("PRONADJENO RESENJE KORISTECI A* - ALGORITAM");
                Mainframe.getInstance().getTextPanel().getTextA().setText("A*  -> Steps: " + numberOfSteps + "  Path: " + length);
                return false;
            }

            for (Cell n : getNeighbors(current)) {
                if (n.wall || n.visited) continue;

                int tentativeG = current.g + 1;

                if (tentativeG < n.g) {
                    n.parent = current;
                    n.g = tentativeG;
                    n.h = heuristic(n, maze.end);
                    n.f = n.g + n.h;

                    if (!openSet.contains(n)) {
                        openSet.add(n);
                    }
                }
            }

            Mainframe.getInstance().updateMazePanel();
            return true;
        }

        private List<Cell> getNeighbors(Cell current) {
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

        private int heuristic(Cell a, Cell b) {
            return Math.abs(a.row - b.row) + Math.abs(a.col - b.col);
        }

        private void path(Cell c) {
            if (c.parent == null) return;
            c.path = true;
            length++;
            path(c.parent);
        }

}
