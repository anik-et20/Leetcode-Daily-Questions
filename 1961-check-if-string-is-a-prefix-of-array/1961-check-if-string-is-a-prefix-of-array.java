class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        if(n == 1){
            return s.equals(words[0]);
        }
        int x = 0;
        for(int i=0; i<n; i++){
            String curr_word = words[i];
            int len = curr_word.length();
            if(x + len > s.length()) return false;
            String sub = s.substring(x, x+len);
            if(curr_word.equals(sub)){
                x += len;
                if(x >= s.length()){
                    return true;
                }
            }else{
                return false;
            }
        }
        if(x != s.length()) return false;
        return true;
    }
}