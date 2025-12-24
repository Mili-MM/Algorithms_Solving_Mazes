package model;

public class Cell implements Comparable<Cell>{

    public int row, col;
    public boolean wall = false;
    public boolean visited = false;
    public boolean path = false;
    public boolean start = false;
    public boolean end = false;
    public Cell parent;

    public int g = Integer.MAX_VALUE;
    public int h = 0;
    public int f = Integer.MAX_VALUE;

    public Cell(int r, int c) {
        row = r;
        col = c;
    }


    @Override
    public int compareTo(Cell other) {
        return Integer.compare(this.f, other.f);
    }


}
