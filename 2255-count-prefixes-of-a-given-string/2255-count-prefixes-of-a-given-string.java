class Solution {
    public int countPrefixes(String[] words, String s) {
        int r = 0;
        for(String w : words) {
            if(w.length() > s.length()) continue;
            int i = 0;
            while(i < w.length() && s.charAt(i) == w.charAt(i)) i++;
            if(i == w.length()) r++;
        }
        return r;
    }
}