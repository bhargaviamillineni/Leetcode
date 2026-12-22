class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for(char ch : s.toCharArray()){
            mp.put(ch , mp.getOrDefault(ch , 0)+1);
        }
        List<Integer> freq = new ArrayList<>(mp.values());
        Collections.sort(freq);
        int dis = freq.size();
        int ans =0;
        int rem = dis - k;
        for(int i=0; i<rem; i++) ans += freq.get(i);
        return ans;
    }
}