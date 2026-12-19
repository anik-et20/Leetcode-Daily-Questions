class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        int ind[] = new int[n];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<prerequisites.length; i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            adj.get(v).add(u);
            ind[u]++;
        }
        for(int i=0; i<n; i++){
            if(ind[i] == 0){
                q.add(i);
            }
        }
        int arr[] = new int[n];
        int s = 0;
        while(!q.isEmpty()){
            int curr = q.remove();
            arr[s++] = curr;
            for(int neigh: adj.get(curr)){
                ind[neigh]--;
                if(ind[neigh] == 0){
                    q.add(neigh);
                }
            }
        }
        if(s != n) return new int[0];
        return arr;
    }
}