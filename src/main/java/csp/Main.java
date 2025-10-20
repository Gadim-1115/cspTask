package csp;

import java.io.InputStream;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: java -cp target/csp-java-1.0.0.jar csp.Main <path-or-resource>");
            System.exit(1);
        }

        CSPGraph g;

        // 1) Classpath resursu kimi yoxla (src/main/resources içindəki fayllar)
        try (InputStream in = Main.class.getClassLoader().getResourceAsStream(args[0])) {
            if (in != null) {
                System.out.println("Reading from classpath resource: " + args[0]);
                g = GraphParser.parseGraph(in);
            } else {
                // 2) Tapılmadısa, fayl sistemi yolu kimi oxu
                Path path = Path.of(args[0]);
                System.out.println("Reading from file path: " + path.toAbsolutePath());
                g = GraphParser.parseGraph(path);
            }
        }

        CSPResult res = Solver.solveCSP(g);
        CSPResult.printSolution(res);
    }
}