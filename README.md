# cspTask — Java CSP solver (AC-3 + Backtracking)

This project is a Java implementation of a simple CSP solver for graph coloring problems, ported from a C/C++ approach:
- Constraints: binary inequality (neighboring vertices must have different colors)
- Inference: AC-3 arc consistency
- Search: backtracking with MRV and LCV heuristics
- Input format: simple text with `colours=K` and edges as `a,b` lines

Your project layout (from the IDE screenshot):
```
cspTask/
├─ pom.xml
├─ src/
│  ├─ main/
│  │  ├─ java/csp/
│  │  │  ├─ AC3.java
│  │  │  ├─ Backtracking.java
│  │  │  ├─ CSPGraph.java
│  │  │  ├─ CSPResult.java
│  │  │  ├─ GraphParser.java
│  │  │  ├─ Heuristics.java
│  │  │  ├─ Main.java
│  │  │  └─ Solver.java
│  │  └─ resources/
│  │     ├─ cspSmall.txt
│  │     ├─ cspTight.txt
│  │     └─ cspTightS.txt
│  └─ test/ (empty)
└─ target/ (build output)
```

## Input file format

- Lines starting with `#` are comments (ignored).
- One line with the color count: `colours=K`
- Each edge as `a,b` (undirected).

Example (cspSmall.txt):
```
colours=3
1,2
2,3
3,1
3,4
```

## How to run

There are two supported ways to supply the input to the solver. Choose the one that matches your current Main/GraphParser code.

### A) If Main supports classpath resource reading
If you updated `Main` and `GraphParser` to read from classpath resources (InputStream) as recommended, you can pass just the resource file name (placed under `src/main/resources`).

- IntelliJ IDEA:
    - Run → Edit Configurations…
    - Program arguments: `cspSmall.txt`
    - Working directory: project root (default is fine)
    - Run the configuration.

- Command line:
  ```bash
  mvn -q -DskipTests package
  # Option 1: run via exec plugin (no need to know jar name)
  mvn -q -DskipTests exec:java -Dexec.mainClass=csp.Main -Dexec.args="cspSmall.txt"

  # Option 2: run the built jar (replace names with your artifactId/version if different)
  java -cp target/<artifactId>-<version>.jar csp.Main cspSmall.txt
  ```

You should see something like:
```
SOLUTION: {1: 1, 2: 2, 3: 3, 4: 2}
```
or `failure` if unsatisfiable.

### B) If Main only reads from a file system path
If you did not add InputStream-based resource reading, pass a file system path instead. You can point directly to the resource file under `src/main/resources`:

- IntelliJ IDEA:
    - Program arguments: `src/main/resources/cspSmall.txt`

- Command line:
  ```bash
  mvn -q -DskipTests package
  mvn -q -DskipTests exec:java -Dexec.mainClass=csp.Main -Dexec.args="src/main/resources/cspSmall.txt"

  # or
  java -cp target/<artifactId>-<version>.jar csp.Main src/main/resources/cspSmall.txt
  ```

If you want to keep using packaged JAR without shipping raw input files, prefer Option A and update `Main`/`GraphParser` to read from resources.

## Recommended code changes to support resources (Option A)

If not already done, update `Main` and `GraphParser` so that you can pass `cspSmall.txt` directly:

```java
// Main.java (core idea)
//try (InputStream in = Main.class.getClassLoader().getResourceAsStream(args[0])) {
//    if (in != null) {
//        g = GraphParser.parseGraph(in);      // read from resource
//    } else {
//        g = GraphParser.parseGraph(Path.of(args[0])); // fallback to file path
//    }
//}
```

```java
// GraphParser.java (overload)
public static CSPGraph parseGraph(InputStream in) throws IOException {
    try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
        return parseGraph(br);
    }
}
```

With this in place, you can simply run with `cspSmall.txt`.

## Build

- Requires Java 17+ and Maven.
- Build:
  ```bash
  mvn -q -DskipTests package
  ```

- Run (choose one):
  ```bash
  # Using exec plugin
  mvn -q -DskipTests exec:java -Dexec.mainClass=csp.Main -Dexec.args="cspSmall.txt"

  # Using the built jar (replace placeholder names)
  java -cp target/<artifactId>-<version>.jar csp.Main cspSmall.txt
  ```

Tip: You can always use an absolute path to avoid working directory issues.

## Algorithms and components

- AC-3 (csp.AC3): Enforces arc consistency on all arcs for inequality constraints.
- Heuristics (csp.Heuristics):
    - MRV: select variable with the minimum remaining values (tie-break by degree).
    - LCV: order values by least-constraining effect on neighbors.
- Backtracking (csp.Backtracking): Depth-first search with MRV/LCV and AC-3 inference at each step.
- Graph parser (csp.GraphParser): Reads the simple text format described above.
- Solver (csp.Solver): Builds domains (1..K), runs AC-3, then backtracking.
- Result (csp.CSPResult): Prints either `failure` or `SOLUTION: {v: c, ...}`.

## Using other instances

Place more instances in `src/main/resources/`:
- `cspTight.txt`
- `cspTightS.txt`
- Your own files following the same format

Then run with their resource names (Option A) or file paths (Option B).

## Troubleshooting

- “Usage…” printed and program exits:
    - You didn’t pass the input argument. Add `cspSmall.txt` (resource) or a file path.
- File not found / NoSuchFileException:
    - If you’re using Option B, use an absolute path or ensure the relative path is correct from your working directory.
- Resource not found:
    - Ensure the filename matches exactly (case-sensitive), the file is under `src/main/resources/`, and you’re passing just the name (e.g., `cspSmall.txt`).
- Always prints `failure`:
    - Check that the file starts with `colours=K` and edges are `a,b`.
    - Verify that `K` is large enough for the graph to be colorable.

buralari AI edib readme haqqinda hec bir fikrim yoxdur