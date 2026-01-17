package Backtracking;

public class RatInMaze {

    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
    static char[] dir = {'U', 'D', 'R', 'L'};

    public static void findPath(int [][] maze, int row, int col, int n, String path) {

        // matrix out of bound
        if(row >= n || col >= n || row < 0 || col < 0) {  
            return;
        }
        // already visited or blocked cell
        if(maze[row][col] == -1 || maze[row][col] == 1) {
            return;
        }
        // path found
        if(row == n-1 && col == n-1) {
            System.out.println(path);
            return;
        }
        // visited mark
        maze[row][col] = -1;

        for(int idx=0; idx<4; idx++) {
            int nr = row + dr[idx];
            int nc = col + dc[idx];
            findPath(maze, nr, nc, n, path + dir[idx]);
        }

        // unvisited mark  -- backtracking step
        maze[row][col] = 0;
    }
    
    public static void main(String[] args) {
        int maze[][] = {{0, 0, 0, 1}, {0, 1, 0, 1}, {0, 0, 0, 0}, {0, 1, 1, 0}};
        // starting row and col is (0, 0) 
        // ending row and col is (n-1, n-1) i.e. n = maze.length 
        findPath(maze, 0, 0, maze.length, " ");
    }
}

// Note : This code is for square matrix i.e. if maze are given in the form square matrix
//        Having some changes if there is different row and col size