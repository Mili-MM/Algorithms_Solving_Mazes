package control;

import algorithms.A;
import algorithms.Algorithm;
import algorithms.Bfs;
import algorithms.Dfs;

public class StateManager {

    private Algorithm alg;

    public StateManager() {
    }

    public void setA(A alg) {
        this.alg = alg;
    }

    public void setBfs(Bfs alg) {
        this.alg = alg;
    }

    public void setDfs(Dfs alg) {
        this.alg = alg;
    }

    public Algorithm getAlg() {
        return alg;
    }
}
