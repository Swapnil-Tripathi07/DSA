class Solution {
    public int[] twoSum(int[] arr, int target) {
        int len = arr.length;
        int start = 0;
        int end = 0;

        for(int i = 0 ; i<len-1 ; i++){
            for(int j = i+1 ;j<len ; j++){
                if(arr[i] + arr[j] == target){
                    start = i;
                    end = j;
                    break;
                }
            }
        }
        int[] answer = new int[2];
        answer[0]= start;
        answer[1] = end;

        return answer;

    }
}