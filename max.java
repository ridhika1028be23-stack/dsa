import java.util.*;

public class MaxAreaOfIsland {

    public static int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    maxArea = Math.max(maxArea, dfs(grid, i, j));
                }
            }
        }

        return maxArea;
    }

    private static int dfs(int[][] grid, int row, int col) {

        // Base Cases
        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length ||
            grid[row][col] == 0) {
            return 0;
        }

        // Mark current cell as visited
        grid[row][col] = 0;

        // Count current cell
        int area = 1;

        // Explore all 4 directions
        area += dfs(grid, row + 1, col); // Down
        area += dfs(grid, row - 1, col); // Up
        area += dfs(grid, row, col + 1); // Right
        area += dfs(grid, row, col - 1); // Left

        return area;
    }

    public static void main(String[] args) {

        int[][] grid = {
                {0,0,1,0,0,0,1,1},
                {1,1,1,0,1,0,1,1},
                {0,1,0,0,1,1,0,0},
                {0,0,0,0,1,0,0,0},
                {1,1,0,1,1,0,1,1}
        };

        int ans = maxAreaOfIsland(grid);

        System.out.println("Maximum Area of Island = " + ans);
    }
}