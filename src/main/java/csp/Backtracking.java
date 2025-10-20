package csp;

import java.util.*;
import java.util.stream.Collectors;

public final class Backtracking {
    private Backtracking() {}

    public static Map<Integer, Integer> solve(CSPGraph g, Map<Integer, List<Integer>> domain) {
        Map<Integer, Integer> A = new HashMap<>();
        Map<Integer, List<Integer>> D = deepCopy(domain);


        if (!AC3.run(D, g)) return null;

        boolean ok = backtrack(A, D, g);
        return ok ? A : null;
    }

    private static boolean backtrack(Map<Integer, Integer> A,
                                     Map<Integer, List<Integer>> D,
                                     CSPGraph g) {
        if (A.size() == g.getVariables().size()) return true;

        int var = Heuristics.selectVariableMRV(g, D, A);
        if (var == -1) return false;

        for (int value : Heuristics.orderLCV(var, g, D, A)) {
            if (isConsistent(var, value, A, g)) {
                A.put(var, value);

                Map<Integer, List<Integer>> Dnext = deepCopy(D);
                Dnext.put(var, List.of(value));


                if (AC3.run(Dnext, g) && backtrack(A, Dnext, g)) return true;

                A.remove(var);
            }
        }
        return false;
    }

    private static boolean isConsistent(int var, int val,
                                        Map<Integer, Integer> A,
                                        CSPGraph g) {
        for (int nb : g.neighbors(var)) {
            Integer assigned = A.get(nb);
            if (assigned != null && assigned == val) return false;
        }
        return true;
    }

    private static Map<Integer, List<Integer>> deepCopy(Map<Integer, List<Integer>> D) {
        return D.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> new ArrayList<>(e.getValue())
                ));
    }
}