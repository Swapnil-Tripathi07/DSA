class Solution {
    int m;
    int n;

    public int minDistance(String word1, String word2) {
        m = word1.length();
        n = word2.length();
        
        int[][] dp = new int[m+1][n+1];

        for(int i = 0 ; i<dp.length ; i++){
            Arrays.fill(dp[i],-1);
        }


        // return solve(word1, word2, 0, 0);   //RECURSION

        return solve(word1,word2,0,0,dp); //MEMOIZATION
    }


    //RECURSION
    public int solve(String s1, String s2, int i, int j) {
        if (i == m) { //characters add karne padenge
            return (s2.length() - j);
        }
        else if (j == n) { //characters delete karne padenge
            return (s1.length() - i);
        }

        if (s1.charAt(i) == s2.charAt(j)) {
            return solve(s1, s2, i + 1, j + 1);
        }

        else {
            int insert = 1 + solve(s1, s2, i, j + 1);
            int delete = 1 + solve(s1, s2, i + 1, j);
            int replace = 1 + solve(s1, s2, i + 1, j + 1);
            return Math.min(insert, Math.min(delete, replace));
        }
    }



    public int solve(String s1, String s2, int i, int j , int[][] dp) {
        if (i == m) { //characters add karne padenge
            return (s2.length() - j);
        }
        else if (j == n) { //characters delete karne padenge
            return (s1.length() - i);
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        if (s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = solve(s1, s2, i + 1, j + 1,dp);
        }

        else {
            int insert = 1 + solve(s1, s2, i, j + 1,dp);
            int delete = 1 + solve(s1, s2, i + 1, j,dp);
            int replace = 1 + solve(s1, s2, i + 1, j + 1,dp);
            return dp[i][j] = Math.min(insert, Math.min(delete, replace));
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna