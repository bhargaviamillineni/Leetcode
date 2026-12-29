class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> mp = new HashMap<>();
        for(String s : strs){
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String ns = new String(ch);
            mp.putIfAbsent(ns , new ArrayList<>());
            mp.get(ns).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}