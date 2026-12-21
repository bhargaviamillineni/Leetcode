class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int cand = -1;
        int c =0;
        for(int num : nums){
            if(c ==0){
                cand = num;
                c =1;
            }else if(num == cand) c++;
            else c--;
        }
        c =0;
        for(int num : nums){
            if(num == cand) c++;
        }
        if(c >= n/2) return cand;
        return -1;
    }
}