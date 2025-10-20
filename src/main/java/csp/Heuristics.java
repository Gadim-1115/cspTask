package csp;

import java.util.*;

public final class Heuristics {
    private Heuristics() {}


    public static int selectVariableMRV(CSPGraph g,
                                        Map<Integer, List<Integer>> domain,
                                        Map<Integer, Integer> assignment) {
        int bestVar = -1;
        int bestSize = Integer.MAX_VALUE;
        int bestDegree = -1;
        for (int v : g.getVariables()) {
            if (assignment.containsKey(v)) continue;
            int size = domain.getOrDefault(v, List.of()).size();
            int degree = g.neighbors(v).size();
            if (size < bestSize || (size == bestSize && degree > bestDegree)) {
                bestVar = v;
                bestSize = size;
                bestDegree = degree;
            }
        }
        return bestVar;
    }


    public static List<Integer> orderLCV(int var,
                                         CSPGraph g,
                                         Map<Integer, List<Integer>> domain,
                                         Map<Integer, Integer> assignment) {
        List<Integer> values = new ArrayList<>(domain.getOrDefault(var, List.of()));
        values.sort(Comparator.comparingInt(v -> conflicts(var, v, g, domain, assignment)));
        return values;
    }

    private static int conflicts(int var, int val,
                                 CSPGraph g,
                                 Map<Integer, List<Integer>> domain,
                                 Map<Integer, Integer> assignment) {
        int cnt = 0;
        for (int nb : g.neighbors(var)) {
            if (assignment.containsKey(nb)) {
                if (Objects.equals(assignment.get(nb), val)) cnt++;
            } else {

                if (domain.getOrDefault(nb, List.of()).contains(val)) cnt++;
            }
        }
        return cnt;
    }
}