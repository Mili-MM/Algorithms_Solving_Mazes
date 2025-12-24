package view;

import javax.swing.*;
import java.awt.*;

public class TextPanel extends JPanel {

    private JTextField textBfs;
    private JTextField textDfs;
    private JTextField textA;

    public TextPanel() {
        this.setLayout(new GridLayout(3,1));
        this.setPreferredSize(new Dimension(300,100));
        textBfs = new JTextField("BFS -> ");
        textDfs = new JTextField("DFS -> ");
        textA = new JTextField("A*  -> ");
        add(textBfs);
        add(textDfs);
        add(textA);
    }


    public JTextField getTextBfs() {
        return textBfs;
    }

    public void setTextBfs(JTextField textBfs) {
        this.textBfs = textBfs;
    }

    public JTextField getTextDfs() {
        return textDfs;
    }

    public void setTextDfs(JTextField textDfs) {
        this.textDfs = textDfs;
    }

    public JTextField getTextA() {
        return textA;
    }

    public void setTextA(JTextField textA) {
        this.textA = textA;
    }
}
