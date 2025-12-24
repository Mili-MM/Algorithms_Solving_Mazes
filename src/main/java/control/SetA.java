package control;

import algorithms.A;
import algorithms.Bfs;
import view.Mainframe;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SetA implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        A alg = new A(Mainframe.getInstance().getCurrMaze());
        Mainframe.getInstance().getManager().setA(alg);
    }
}
