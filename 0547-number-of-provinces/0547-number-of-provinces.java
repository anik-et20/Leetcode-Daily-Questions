class Solution {
    public void dfs(int[][] arr, boolean visit[], int curr){
        visit[curr] = true;
        for(int i=0; i<arr.length; i++){
            if(arr[curr][i] == 1){
                if(!visit[i]) dfs(arr, visit, i);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean visit[] = new boolean[n];
        int count = 0;
        for(int i=0; i<n; i++){
            if(!visit[i]){
                dfs(isConnected, visit, i);
                count++;
            }
        }
        return count;
    }
}