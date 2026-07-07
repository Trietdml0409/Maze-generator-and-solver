1. Represent the maze as a grid

The maze is a 2D array where walls and open paths are encoded. Each "cell" has 4 potential walls (N, S, E, W) that can be opened or kept.

2. Generate the maze — Recursive Backtracking (DFS)

Start at a random cell, mark it visited = true
Pick a random visited = false neighbour → knock down the wall between them → move there → repeat
When stuck (all neighbours visited), backtrack
Result: a perfect maze — every cell reachable, no loops

3. Solve the maze — BFS (shortest path)

Start from S, explore neighbours layer by layer
Track which cell you came from (parent map)
When E is reached, trace back through the parent map → that's your shortest path

4. Visualize
Print the grid to console — █ for walls, spaces for passages, · for the solution path, S/E for start and end.


The Maze use the Unicode character █ which renders as a solid filled block in most terminals — making it look graphical