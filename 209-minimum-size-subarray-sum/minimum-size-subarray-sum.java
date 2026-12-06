class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int count = 0;
        int i = 0;
        int j = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;

        while(j < nums.length) {

            sum += nums[j];

            while(sum >= target) {

                count = j - i + 1;
                min = Math.min(min, count);

                sum -= nums[i];
                i++;
            }

            j++;
        }

        return min == Integer.MAX_VALUE ? 0 : min;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna