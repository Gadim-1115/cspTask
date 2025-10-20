package csp;

import java.util.*;

public final class Solver {
    private Solver() {}


    public static CSPResult solveCSP(CSPGraph g) {

        Map<Integer, List<Integer>> domain = new HashMap<>();
        int k = g.getColours();
        List<Integer> kVals = new ArrayList<>();
        for (int c = 1; c <= k; c++) kVals.add(c);
        for (int v : g.getVariables()) {
            domain.put(v, new ArrayList<>(kVals));
        }


        boolean consistent = AC3.run(domain, g);
        if (!consistent) {
            CSPResult r = new CSPResult();
            r.solved = false;
            r.assignment = Map.of();
            return r;
        }


        Map<Integer, Integer> sol = Backtracking.solve(g, domain);
        CSPResult r = new CSPResult();
        r.solved = sol != null;
        r.assignment = sol != null ? sol : Map.of();
        return r;
    }
}