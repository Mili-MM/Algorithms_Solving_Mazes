package control;

import view.Mainframe;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StepAction implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        Mainframe.getInstance().getManager().getAlg().step();
    }
}
