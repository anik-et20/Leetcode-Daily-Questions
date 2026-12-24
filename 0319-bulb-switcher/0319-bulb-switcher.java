class Solution {
    public int bulbSwitch(int n) {
        if(n == 0) return 0;
        if(n<=3) return 1;
        // int on = 1;
        // for(int i=2; i<=n; i++){
        //     int count = 2;
        //     for(int j=2; j<=i/2; j++){
        //         if(i % j == 0) count++;
        //     }
        //     if(count % 2 != 0){
        //         on++;
        //     }
        // }
        // return on;
        int ans = (int)Math.sqrt(n);
        return ans;
    }
}