class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        k = k % (m * n);

        //Approach = simple last element ko temp me store karayenge. Last se element ko shift karna start kerenge
        //aur 1st wale element ko jo last element store karaya tha, usse replace kar denge.

        //Aisa K times karnenge, tabhi while loop lagaya hai.

        while (k > 0) {
            int temp = grid[m - 1][n - 1];

            for (int i = m; i >= 1; i--) {
                for (int j = n; j >= 1; j--) {
                    if (i == 1 && j == 1) {
                        grid[0][0] = temp;
                    } else if (j == 1) {
                        grid[i - 1][j - 1] = grid[i - 2][n - 1];
                    } else {
                        grid[i - 1][j - 1] = grid[i - 1][j - 2];
                    }
                }
            }
            k--;
        }

        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {
            list.add(new ArrayList<Integer>());
            for (int j = 0; j < grid[0].length; j++) {
                list.get(i).add(grid[i][j]);
            }
        }

        return list;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna