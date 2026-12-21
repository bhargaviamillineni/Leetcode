class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int s1 = cost[0];
        int s2 = cost[1];
        for(int i=2; i<n; i++){
            int mins =cost[i] + Math.min(s1 , s2);
            s1 = s2;
            s2 = mins;
        }
        return Math.min(s1 , s2);
    }
}