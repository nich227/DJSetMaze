# DJSetMaze

**Knight's Adventure** is a Java Swing maze generator written by Kevin Chen in 2018 for a data structures assignment, due November 24, 2018.

The program asks for a number of rows and columns, generates a random maze, and draws it in a scrollable window. The entrance is at the upper-left corner and the exit is at the lower-right corner.

## Data structures and algorithm

Each cell starts in its own disjoint set with all four walls intact. The generator builds a list of every interior wall, shuffles it, and considers each wall once:

1. If the two cells belong to different sets, the wall between them is removed from both cells and the sets are joined.
2. If the cells are already connected, the wall is left in place.
3. Generation stops as soon as all cells belong to one set.

Walls are only removed when two separate components are joined, so the result is a perfect maze: every cell is reachable, with exactly one path between any two cells.

This is randomized Kruskal's algorithm on the grid graph. The wall order is uniformly shuffled, but randomized Kruskal does not make every possible perfect maze equally likely.

The disjoint-set implementation uses union by rank and path compression. It is attributed to Mark Allen Weiss in `DisjSets.java`.

For a maze with `V` cells and `E` interior walls, generation takes `O(E α(V))` time and `O(V)` space, where `α` is the inverse Ackermann function. A rectangular grid has fewer than `2V` interior walls, so the time is effectively `O(V α(V))`.

## Requirements

- JDK 11
- Apache NetBeans 9.0, or another environment that supports NetBeans Ant projects

## Running the project

Open the project folder in NetBeans and run it. The main class is:

```text
djsetmaze.Input
```

With Apache Ant, the equivalent commands are:

```sh
ant clean jar
java -jar dist/DJSetMaze.jar
```

Enter the desired number of rows and columns, then select **Generate!**.

## Source layout

- `src/djsetmaze/Input.java` — input window, validation, and application entry point
- `src/djsetmaze/MazeCreator.java` — randomized maze generation
- `src/djsetmaze/DisjSets.java` — disjoint-set data structure
- `src/djsetmaze/Block.java` — wall state for one maze cell
- `src/djsetmaze/MazeGUI.java` — Swing rendering and scrolling
- `src/djsetmaze/RandIntGen.java` — random integer helper
- `deprecated_src/` — earlier prototypes retained for reference; not part of the application build
