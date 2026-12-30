class Solution {
    public int findShortestSubArray(int[] nums) {
        int[] count = new int[50000];
        int[] first = new int[50000];
        int max = 0;
        int ans = nums.length;
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            if (count[n] == 0)
                first[n] = i;
            count[n]++;
            if (count[n] > max) {
                max = count[n];
                ans = i - first[n] + 1;
            } 
            else if (count[n] == max) {
                ans = Math.min(ans, i - first[n] + 1);
            }
        }
        return ans;
    }
}