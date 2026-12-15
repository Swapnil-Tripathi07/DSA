import java.util.*;

class Solution {

    int minRow, minCol, maxRow, maxCol;

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];

        ArrayList<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (!visited[i][j] && land[i][j] == 1) {

                    minRow = i; //starting cells ki index find karta hai
                    minCol = j;
                    maxRow = i; // max row, last cells ki index find karta hai
                    maxCol = j;

                    dfs(land, visited, i, j);

                    ans.add(new int[]{minRow, minCol, maxRow, maxCol});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    public void dfs(int[][] grid, boolean[][] visited, int i, int j) {

        if (i < 0 || i >= grid.length ||
            j < 0 || j >= grid[0].length) {
            return;
        }

        if (visited[i][j] || grid[i][j] == 0) {
            return;
        }

        visited[i][j] = true;

        minRow = Math.min(minRow, i);
        minCol = Math.min(minCol, j);   //Ye saare cells ki boundary find karta hai.

        maxRow = Math.max(maxRow, i);
        maxCol = Math.max(maxCol, j);

        // Up
        dfs(grid, visited, i - 1, j);

        // Right
        dfs(grid, visited, i, j + 1);

        // Down
        dfs(grid, visited, i + 1, j);

        // Left
        dfs(grid, visited, i, j - 1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna