class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] prefixMax = new int[n];
        int[] suffixMax = new int[n];

        prefixMax[0] = height[0];
        suffixMax[n-1] = height[n-1];

        for(int i = 1 ; i<n ; i++){
            prefixMax[i] = Math.max(prefixMax[i-1],height[i]);
            suffixMax[n-i-1] = Math.max(suffixMax[n-i],height[n-i-1]);
        }
        int tapWater = 0;

        for(int i = 1 ; i<n ; i++){
            tapWater += Math.min(prefixMax[i],suffixMax[i]) - height[i];
        }

        return tapWater;
    }
}