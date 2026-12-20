class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        if(n == 1) return 0;
        long total_sum = 0;
        for(int j=0; j<n-1; j++){
            int mini = nums[j];
            int maxi = nums[j];
            for(int i=j+1; i<n; i++){
                maxi = Math.max(nums[i], maxi);
                mini = Math.min(nums[i], mini);
                total_sum += maxi - mini;
            }
        }
        return total_sum;
    }
}