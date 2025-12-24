package algorithms;

import com.sun.tools.javac.Main;
import model.Cell;
import model.Maze;
import view.Mainframe;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Bfs implements Algorithm{

    private Queue<Cell> queue = new LinkedList<>();
    private Maze maze;
    private Cell curr;
    private int numberOfSteps = 0;
    private int length = 0;

    public Bfs(Maze maze) {
        this.maze = maze;
        queue.add(maze.start);
        maze.start.visited = true;
    }

    @Override
    public boolean step() {
        if (queue.isEmpty()){
            System.out.println("NIJE MOGUCE NACI RESENJE KORISTECI BFS - ALGORITAM");
            return false;
        }

        Cell current = queue.poll();
        numberOfSteps++;

        if (current == maze.end){
            curr = current;
            path(curr);
            Mainframe.getInstance().updateMazePanel();
            System.out.println("PRONADJENO RESENJE KORISTECI BFS - ALGORITAM");
            Mainframe.getInstance().getTextPanel().getTextBfs().setText("BFS -> Steps: " + numberOfSteps + "  Path: " + length);
            return false;
        }

        for (Cell n : getNeighbors(current)) {
            if (!n.visited && !n.wall) {
                n.visited = true;
                n.parent = current;
                queue.add(n);
            }
            Mainframe.getInstance().updateMazePanel();
        }
        return true;
    }

    private List<Cell> getNeighbors(Cell current) {
        List<Cell> lista = new ArrayList<>();
        int i = current.row;
        int j = current.col;
        if(i+1 < maze.rows){
            lista.add(maze.grid[i+1][j]);
        }
        if(i-1 >= 0){
            lista.add(maze.grid[i-1][j]);
        }
        if(j+1 < maze.cols){
            lista.add(maze.grid[i][j+1]);
        }
        if(j-1 >= 0){
            lista.add(maze.grid[i][j-1]);
        }

        return lista;
    }

    public void path(Cell c){
        if(c.parent == null){
            return;
        }
        length++;
        c.path = true;
        path(c.parent);
    }



}
