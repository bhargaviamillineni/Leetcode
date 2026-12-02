class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        for(int i=1; i<=n/2; i++){
            if(n%i == 0){
                StringBuilder sb = new StringBuilder();
                String str = s.substring(0,i);
                while(sb.length() < n) sb.append(str);
                if(sb.toString().equals(s)) return true;
            }
        }
        return false;
    }
}