package csp;

import java.util.*;

public class CSPGraph {

    private final Map<Integer, List<Integer>> adj = new HashMap<>();
    private final List<Integer> variables = new ArrayList<>();
    private int k = 0;

    public void setColours(int k) {
        this.k = k;
    }

    public int getColours() {
        return k;
    }

    public void addEdge(int a, int b) {
        adj.computeIfAbsent(a, _ -> new ArrayList<>()).add(b);
        adj.computeIfAbsent(b, _ -> new ArrayList<>()).add(a);
    }

    public void ensureVertex(int v) {
        adj.computeIfAbsent(v, _ -> new ArrayList<>());
    }

    public void finalizeVariables() {
        variables.clear();
        variables.addAll(adj.keySet());
        Collections.sort(variables);
    }

    public Map<Integer, List<Integer>> getAdj() {
        return adj;
    }

    public List<Integer> getVariables() {
        return variables;
    }

    public List<Integer> neighbors(int v) {
        return adj.getOrDefault(v, List.of());
    }
}