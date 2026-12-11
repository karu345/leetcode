class Solution {
    public int mostWordsFound(String[] sentences) {
        int ans = 0;
        for(int i = 0; i < sentences.length; i++){
            String curr = sentences[i];
            int w = 1;
            for(int j = 0; j < curr.length(); j++){
                if(curr.charAt(j) == ' '){
                    w++;
                }
            }
            ans = Math.max(ans, w);
        }
        return ans;
    }
}