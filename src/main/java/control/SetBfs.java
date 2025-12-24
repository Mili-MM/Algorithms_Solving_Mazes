package control;

import algorithms.A;
import algorithms.Algorithm;
import algorithms.Bfs;
import view.Mainframe;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SetBfs implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        Bfs alg = new Bfs(Mainframe.getInstance().getCurrMaze());
        Mainframe.getInstance().getManager().setBfs(alg);
    }
}
