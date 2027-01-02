class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)) set.add(ch-'0');
        }
        int[] arr = new int[set.size()];
        int idx =0;
        for(int num : set){
            arr[idx++] = num;
        }
        Arrays.sort(arr);
        if(set.size() <= 1) return -1;
        return arr[arr.length - 2];
    }
}