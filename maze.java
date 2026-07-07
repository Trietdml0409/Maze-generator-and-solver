import java.util.*;

public class maze {
    //Numer of rows and cols 
    static final int ROWS = 12;
    static final int COLS = 24; 

    static char[][] tableGenerator(){
        //if rows = 3 and cols = 3
        //wall | cell | wall | cell | wall | cell | wall
        //3 cells + 4 walls = 7 slots
        int gridRows = 2*ROWS + 1;
        int gridCols = 2*COLS + 1;

        //The grid table (2d array)
        char[][] grid = new char[gridRows][gridCols];

        //Fill up the table with walls █
        for(int r = 0; r<gridRows; r++){
            for(int c = 0; c<gridCols; c++){
                //The position (r,c) is filled with █
                grid[r][c] = '█';
            }
        }

        

        //After filling walls, open the cells
        for(int r=0; r<ROWS;r++){
            for(int c=0; c<COLS; c++){
                //The position [r*2+1][c*2+1] are opend
                grid[r*2+1][c*2+1] = ' ';
            }
        }

        return grid;


    }


    //Save the cells that have been visited by creating a list of boolean
    //This is the rows and cols of cells, not the whole grid table
    static boolean[][] visited = new boolean[ROWS][COLS];

    //Generate the maze with depth-first search
    static void dfs(int r, int c, char[][] grid){
        visited[r][c] = true;

        //A controller to adjust the direction
        //Direction: up, down, left, right
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};
        List<int[]> dirs = new ArrayList<>(Arrays.asList(directions));
        //Randomly shuffle the order
        Collections.shuffle(dirs);

        //Select the random direction
        for(int[] d: dirs){
            //Random direction
            //This is the position of the neighbor cell
            int nr = r + d[0]; // neighbour row
            int nc = c + d[1]; // neighbour col

            //Base case
            //Last in first out, with the new cell insert and exclude if it does not satisfy the condition
            //If this condition is not satisfied, then the whole function will end
            if(nr>=0 && nc>=0 && nr < ROWS && nc< COLS && visited[nr][nc] == false){
                //Open the grid between 2 cells
                grid[2*r + 1 + d[0]][2*c + 1 + d[1]] = ' ';
                //Repeat the recursion
                dfs(nr,nc,grid);
            }
        }
    }

    static void bfs(char[][] grid){
        //Start at a selected root
        int sr = 1; //Start row position
        int sc = 1; //Start column position
        int er = 2*ROWS - 1; //End row position
        int ec = 2*COLS - 1; //End collumn position



        boolean[][] visited = new boolean[2*ROWS+1][2*COLS+1];
        Queue<int[]> queue = new LinkedList<>();
        int[] prev = new int[(2*ROWS+1)*(2*COLS+1)];
        Arrays.fill(prev, -1);

        // Put the start position in the queue
        queue.add(new int[]{sr, sc});
        //Mark the start position as visited
        visited[sr][sc] = true;

        //The direction
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

        while(!queue.isEmpty()){
            //Take the value in the front of the queue
            int[] current = queue.poll();
            int r = current[0];
            int c = current[1];

            //Stop if we reach the end
            if (r == er && c==ec) break;

            //check all 4 directions
            for(int[] d: directions){
                int nr = r + d[0];
                int nc = c + d[1];

                //The explored cell should not be visited
                //It notice the open cell, only move through open space
                //This is grid coordinate
                if (nr >= 0 && nc >= 0 && nr < 2*ROWS+1 && nc < 2*COLS+1
                && !visited[nr][nc] && grid[nr][nc] == ' '){
                    visited[nr][nc] = true;
                    queue.add(new int[]{nr,nc});
                    prev[nr * (2*COLS+1) + nc] = r * (2*COLS+1) + c;  // record parent
                }

                
            }



        }

        // Walk back from end to start
        int cur = er * (2*COLS+1) + ec;
        int start = sr * (2*COLS+1) + sc;

        while (cur != start) {
                int row = cur / (2*COLS+1);
                int col = cur % (2*COLS+1);
                grid[row][col] = '.';         // mark the path
                cur = prev[cur];
            }

        // Print the solved maze
        for (char[] row : grid)
            System.out.println(new String(row));



    }

    public static void main(String[] args){
        
        char[][] grid = tableGenerator();
        System.out.println("Generating the maze");
        dfs(0,0,grid);
        //print after DFS
        for(char[] row: grid){
            System.out.println(new String(row));
        }
        System.out.println("Solving the maze");
        bfs(grid);
    }
    
}