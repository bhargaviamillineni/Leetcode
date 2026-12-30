class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String , Integer> mp = new HashMap<>();
        for(String s : arr){
            mp.put(s , mp.getOrDefault(s, 0)+1);
        }
        int c=1;
        for(String s : arr){
            if (mp.get(s) == 1) {
                if (c == k) return s;
                c++;
            }
        }
        return "";
    }
}