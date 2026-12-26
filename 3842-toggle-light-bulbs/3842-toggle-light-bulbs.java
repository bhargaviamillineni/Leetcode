class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        int n = bulbs.size();
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i=0; i<n; i++){
            mp.put(bulbs.get(i) , mp.getOrDefault(bulbs.get(i) , 0)+1);
        }
        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
            if(entry.getValue() % 2 != 0){
            res.add(entry.getKey());
            }
        }
        Collections.sort(res);
        return res;
    }
}