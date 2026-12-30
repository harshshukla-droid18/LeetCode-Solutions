class Solution {

    public int islandPerimeter(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int perimeter = 0;

        // Traverse complete grid
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                // Only process land cells
                if (grid[i][j] == 1) {

                    // Every land cell has 4 sides
                    perimeter += 4;

                    // Check upper neighbour
                    if (i > 0 && grid[i - 1][j] == 1) {
                        perimeter -= 2;
                    }

                    // Check left neighbour
                    if (j > 0 && grid[i][j - 1] == 1) {
                        perimeter -= 2;
                    }
                }
            }
        }

        return perimeter;
    }
}