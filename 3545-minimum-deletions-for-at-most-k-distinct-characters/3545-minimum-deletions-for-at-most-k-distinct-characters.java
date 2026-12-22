class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        List<Integer> lt = new ArrayList<>();
        int freq[] = new int[26];
        for(char ch: s.toCharArray()){
            freq[ch-'a']++;
        }
        int count = 0;
        for(int i: freq){
            if(i != 0){
                lt.add(i);
                count++;
            }
        }
        Collections.sort(lt);
        if(count - k <= 0) return 0;
        int ans = 0;
        for(int i: lt){
            if(count - k <= 0){
                return ans;
            }
            ans += i;
            count--;
        }
        return ans;
    }
}