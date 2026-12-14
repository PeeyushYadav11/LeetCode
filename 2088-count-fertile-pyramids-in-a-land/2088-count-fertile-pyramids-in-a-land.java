class Solution {
    public int countPyramids(int[][] grid) {
        int result = solve(grid);

        // Restore original grid
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                grid[i][j] = grid[i][j] > 0 ? 1 : 0;
            }
        }

        reverse(grid);

        result += solve(grid);

        return result;
    }

    void reverse(int[][] grid) {
        int left = 0;
        int right = grid.length - 1;

        while (left < right) {
            int[] temp = grid[left];
            grid[left] = grid[right];
            grid[right] = temp;

            left++;
            right--;
        }
    }

    int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {

                if (grid[i][j] > 0) {
                    grid[i][j] = Math.min(
                        grid[i-1][j-1],
                        Math.min(grid[i-1][j], grid[i-1][j+1])
                    ) + 1;

                    result += grid[i][j] - 1;
                }
            }
        }

        return result;
    }
}