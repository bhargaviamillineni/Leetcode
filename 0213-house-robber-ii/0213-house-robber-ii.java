class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 0) return 0;
        if(n == 1) return nums[0];
        int max1 = solve(nums , 0 , n-2);
        int max2 = solve(nums , 1, n-1);
        return Math.max(max1 , max2);
    }
    public int solve(int[] nums , int l , int h){
        int n = nums.length;
        if(l == h) return nums[l];
        int prev1 = nums[l];
        int prev2 = Math.max(prev1 , nums[l+1]);
        for(int i=l+2; i<=h; i++){
            int cur = Math.max(prev1+nums[i] , prev2);
            prev1 = prev2;
            prev2 = cur;
        }
        return prev2;
    }
}