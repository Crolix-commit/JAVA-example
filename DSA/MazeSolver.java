import java.util.Scanner;

public class MazeSolver {
    static int[][] maze;      // The maze grid
    static int[][] solution;  // To store the solution path
    static int N;             // Dimension of the maze

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input maze size
        System.out.println("Enter the size of the maze (N x N):");
        N = scanner.nextInt();
        maze = new int[N][N];
        solution = new int[N][N];

        // Input maze grid
        System.out.println("Enter the maze grid (0 for blocked, 1 for open):");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                maze[i][j] = scanner.nextInt();
            }
        }

        // Solve the maze
        if (solveMaze(0, 0)) {
            System.out.println("Solution path:");
            printSolution();
        } else {
            System.out.println("No solution exists for the given maze.");
        }

        scanner.close();
    }

    // Recursive method to solve the maze
    public static boolean solveMaze(int x, int y) {
        // Base case: Reach the bottom-right corner
        if (x == N - 1 && y == N - 1 && maze[x][y] == 1) {
            solution[x][y] = 1;
            return true;
        }

        // Check if the current cell is valid
        if (isValidMove(x, y)) {
            // Mark the cell as part of the solution path
            solution[x][y] = 1;

            // Move down
            if (solveMaze(x + 1, y)) return true;

            // Move right
            if (solveMaze(x, y + 1)) return true;

            // Backtrack: Unmark the cell
            solution[x][y] = 0;
        }

        return false;
    }

    // Check if the current cell is valid
    public static boolean isValidMove(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < N && maze[x][y] == 1 && solution[x][y] == 0;
    }

    // Print the solution matrix
    public static void printSolution() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(solution[i][j] + " ");
            }
            System.out.println();
        }
    }
}