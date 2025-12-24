package view;

import control.*;
import model.MatrixCollection;
import model.Maze;

import javax.swing.*;
import java.awt.*;

public class Mainframe extends JFrame {

    private static Mainframe instance;
    private JPanel centerPanel;
    private JPanel topPanel;
    private TextPanel textPanel;
    private JPanel rightPanel;
    private StateManager manager;
    private Maze currMaze;
    private MatrixCollection matrixCollection;

    private Mainframe(){
        initialise();
    }

    public static Mainframe getInstance(){
        if(instance == null){
            instance = new Mainframe();
        }
        return instance;
    }

    private void initialise(){
        setTitle("Inteligentni Agent");

        matrixCollection = new MatrixCollection();

        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        manager = new StateManager();

        centerPanel = new JPanel(new BorderLayout());
        add(centerPanel, BorderLayout.CENTER);
        centerPanel.setPreferredSize(new Dimension(400,400));

        topPanel = new JPanel(new FlowLayout());
        Button buttonBFS = new Button(" BFS ");
        buttonBFS.addActionListener(new SetBfs());
        Button buttonDFS = new Button(" DFS ");
        buttonDFS.addActionListener(new SetDfs());
        Button buttonA = new Button(" A* ");
        buttonA.addActionListener(new SetA());
        topPanel.add(buttonBFS);
        topPanel.add(buttonDFS);
        topPanel.add(buttonA);
        topPanel.setPreferredSize(new Dimension(300,50));
        add(topPanel,BorderLayout.NORTH);

        rightPanel = new JPanel();
        rightPanel.setPreferredSize(new Dimension(100,300));
        rightPanel.setLayout(new GridLayout(2,1));
        Button buttonStep = new Button("NEW STEP");
        buttonStep.addActionListener(new StepAction());

        Button buttonReset = new Button("RESET");
        buttonReset.addActionListener(new ResetMazeAction());
        rightPanel.add(buttonStep);
        rightPanel.add(buttonReset);

        add(rightPanel, BorderLayout.EAST);

        textPanel = new TextPanel();
        add(textPanel, BorderLayout.SOUTH);


        setMinimumSize(new Dimension(400, 300));
        setResizable(true);
        setVisible(true);
    }

    public void setMazePanel(MazePanel panel){
        centerPanel.removeAll();
        centerPanel.add(panel, BorderLayout.CENTER);
        centerPanel.revalidate();
        centerPanel.repaint();
        currMaze = panel.getMaze();
    }

    public void updateMazePanel(){
        centerPanel.revalidate();
        centerPanel.repaint();
    }


    public StateManager getManager() {
        return manager;
    }

    public Maze getCurrMaze() {
        return currMaze;
    }

    public TextPanel getTextPanel() {
        return textPanel;
    }

    public MatrixCollection getMatrixCollection() {
        return matrixCollection;
    }
}


