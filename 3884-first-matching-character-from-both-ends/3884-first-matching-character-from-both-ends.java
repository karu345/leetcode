class Solution {
    public int firstMatchingIndex(String s) {
        int l = 0;
        int r = s.length()-1;
        int ans = -1;
        while(l <= r){
            if(s.charAt(l) == s.charAt(r)){
                if(ans != -1){
                    ans = Math.min(ans, l);
                }else{
                    ans = l;
                }
            }
            l++;
            r--;
        }
        return ans;
    }
}