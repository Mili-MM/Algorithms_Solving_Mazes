package control;

import com.sun.tools.javac.Main;
import model.Maze;
import view.Mainframe;
import view.MazePanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResetMazeAction implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        Maze maze = Mainframe.getInstance().getMatrixCollection().makeMaze3();
        MazePanel mazePanel = new MazePanel(maze);
        Mainframe.getInstance().setMazePanel(mazePanel);
    }


}
