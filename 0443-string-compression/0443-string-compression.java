class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i=0;
        int idx =0;
        while(i < n){
            char ch = chars[i];
            int cnt =0;
            while(i < n && chars[i] == ch){
                cnt++;
                i++;
            }
            chars[idx++] = ch;
            if(cnt > 1){
                String c = String.valueOf(cnt);
                for(int j=0; j<c.length(); j++){
                    chars[idx++] = c.charAt(j);
                }
            }
        }
        return idx;
    }
}