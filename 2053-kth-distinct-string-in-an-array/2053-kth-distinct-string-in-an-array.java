class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hs = new HashMap<>();
        for(String s: arr){
            hs.put(s, hs.getOrDefault(s,0)+1);
        }
        for (String s : arr) {
            if (hs.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }
        return "";
    }
}