package csp;

import java.util.Map;

public class CSPResult {
    public boolean solved = false;
    public Map<Integer, Integer> assignment;

    public static void printSolution(CSPResult result) {
        if (result == null || !result.solved) {
            System.out.println("failure");
            return;
        }
        System.out.print("SOLUTION: {");
        boolean first = true;
        for (var e : result.assignment.entrySet()) {
            if (!first) System.out.print(", ");
            System.out.print(e.getKey() + ": " + e.getValue());
            first = false;
        }
        System.out.println("}");
    }
}