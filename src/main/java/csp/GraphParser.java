package csp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class GraphParser {
    private GraphParser() {}

    // Fayl yolundan oxu
    public static CSPGraph parseGraph(Path path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            return parseGraph(br);
        }
    }

    // Classpath resursundan oxu
    public static CSPGraph parseGraph(InputStream in) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            return parseGraph(br);
        }
    }

    // Ortaq parse məntiqi
    private static CSPGraph parseGraph(BufferedReader br) throws IOException {
        CSPGraph g = new CSPGraph();
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            if (line.startsWith("colours")) {
                int eq = line.indexOf('=');
                int k = Integer.parseInt(line.substring(eq + 1).trim());
                g.setColours(k);
            } else {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    int a = Integer.parseInt(parts[0].trim());
                    int b = Integer.parseInt(parts[1].trim());
                    g.ensureVertex(a);
                    g.ensureVertex(b);
                    g.addEdge(a, b);
                }
            }
        }
        g.finalizeVariables();
        return g;
    }
}