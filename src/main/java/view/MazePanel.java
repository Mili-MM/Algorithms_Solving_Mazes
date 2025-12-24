package view;

import model.Cell;
import model.Maze;

import javax.swing.*;
import java.awt.*;

public class MazePanel extends JPanel {

        private Maze maze;
        private final int cellSize = 50;

        public MazePanel(Maze maze) {
            this.maze = maze;
            setPreferredSize(new Dimension(
                    maze.getCols() * cellSize,
                    maze.getRows() * cellSize
            ));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            int mazeWidth = maze.getCols() * cellSize;
            int mazeHeight = maze.getRows() * cellSize;

            int startX = (getWidth() - mazeWidth) / 2;
            int startY = (getHeight() - mazeHeight) / 2;

            for (int r = 0; r < maze.getRows(); r++) {
                for (int c = 0; c < maze.getCols(); c++) {
                    Cell cell = maze.getCell(r, c);

                    if (cell.wall) g.setColor(Color.BLACK);
                    else if (cell.start) g.setColor(Color.GREEN);
                    else if (cell.end) g.setColor(Color.RED);
                    else if (cell.path) g.setColor(Color.YELLOW);
                    else if (cell.visited) g.setColor(Color.CYAN);
                    else g.setColor(Color.WHITE);

                    g.fillRect(startX + c * cellSize, startY + r * cellSize, cellSize, cellSize);
                    g.setColor(Color.GRAY);
                    g.drawRect(startX + c * cellSize, startY + r * cellSize, cellSize, cellSize);
                }
            }
        }

    public Maze getMaze() {
        return maze;
    }
}
