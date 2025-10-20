package csp;

import java.util.*;


public final class AC3 {
    private AC3() {}

    private static boolean revise(int X, int Y, Map<Integer, List<Integer>> domain) {
        boolean revised = false;
        List<Integer> dx = domain.getOrDefault(X, List.of());
        List<Integer> dy = domain.getOrDefault(Y, List.of());
        List<Integer> newDomain = new ArrayList<>();

        for (int x : dx) {
            boolean supported = false;
            for (int y : dy) {
                if (x != y) {
                    supported = true;
                    break;
                }
            }
            if (supported) newDomain.add(x);
            else revised = true;
        }
        if (revised) domain.put(X, newDomain);
        return revised;
    }

    public static boolean run(Map<Integer, List<Integer>> domain, CSPGraph g) {
        Deque<int[]> q = new ArrayDeque<>();
        for (var e : g.getAdj().entrySet()) {
            int X = e.getKey();
            for (int Y : e.getValue()) q.add(new int[]{X, Y});
        }

        while (!q.isEmpty()) {
            int[] arc = q.removeFirst();
            int X = arc[0], Y = arc[1];

            if (revise(X, Y, domain)) {
                List<Integer> dx = domain.getOrDefault(X, List.of());
                if (dx.isEmpty()) return false;
                for (int Z : g.neighbors(X)) {
                    if (Z != Y) q.add(new int[]{Z, X});
                }
            }
        }
        return true;
    }
}
