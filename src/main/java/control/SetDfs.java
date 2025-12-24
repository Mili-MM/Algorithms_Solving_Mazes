package control;

import algorithms.Bfs;
import algorithms.Dfs;
import view.Mainframe;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SetDfs implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        Dfs alg = new Dfs(Mainframe.getInstance().getCurrMaze());
        Mainframe.getInstance().getManager().setDfs(alg);
    }
}
