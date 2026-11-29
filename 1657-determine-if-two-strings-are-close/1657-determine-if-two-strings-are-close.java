class Solution {
    public boolean closeStrings(String word1, String word2) {
        int l1 = word1.length();
        int l2 = word2.length();
        if(l1 != l2){
            return false;
        }
        HashMap<Character, Integer> hm = new HashMap<>();
        HashMap<Character, Integer> hm1 = new HashMap<>();
        for(int i = 0; i < l1; i++){
            if(!hm.containsKey(word1.charAt(i))){
                hm.put(word1.charAt(i), 1);
            }else{
                hm.put(word1.charAt(i), hm.get(word1.charAt(i))+1);
            }
        }
        for(int i = 0; i < l2; i++){
            if(!hm.containsKey(word2.charAt(i))){
                return false;
            }
            if(!hm1.containsKey(word2.charAt(i))){
                hm1.put(word2.charAt(i), 1);
            }else{
                hm1.put(word2.charAt(i), hm1.get(word2.charAt(i))+1);
            }
        }
        if(hm.equals(hm1)){
            return true;
        }
        int arr[] = new int[hm.size()];
        int arr1[] = new int[hm1.size()];
        int j = 0;
        for(int i = 0; i < l1; i++){
            if(hm.containsKey(word1.charAt(i))){
                arr[j] = hm.get(word1.charAt(i));
                hm.remove(word1.charAt(i));
                j++;
            }
        }
        j = 0;
        for(int i = 0; i < l2; i++){
            if(hm1.containsKey(word2.charAt(i))){
                arr1[j] = hm1.get(word2.charAt(i));
                hm1.remove(word2.charAt(i));
                j++;
            }
        }
        Arrays.sort(arr);
        Arrays.sort(arr1);
        if(Arrays.equals(arr, arr1)){
            return true;
        }
        return false;
    }
}