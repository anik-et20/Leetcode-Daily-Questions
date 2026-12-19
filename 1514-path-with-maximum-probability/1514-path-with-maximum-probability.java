class Solution {
    public class Pair implements Comparable<Pair>{
        int node;
        double prob;
        Pair(int node, double prob){
            this.node = node;
            this.prob = prob;
        }
        public int compareTo(Pair p){
            if(this.prob == p.prob) return this.node - p.node;
            return Double.compare(this.prob, p.prob);
        }

    }
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            double pro = succProb[i];
            adj.get(u).add(new Pair(v,pro));
            adj.get(v).add(new Pair(u,pro));
        }
        double ans[] = new double[n];
        ans[start_node] = 1;
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
       pq.add(new Pair(start_node, 1.0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            int curr_node = curr.node;
            double curr_prob = curr.prob;
            if(curr_prob < ans[curr_node]) {
                continue;
            }
            for(Pair neigh: adj.get(curr_node)){
                double total = curr_prob*neigh.prob;
                if(total > ans[neigh.node]){
                    ans[neigh.node] = total;
                    pq.add(new Pair(neigh.node, total));
                }
            }
        }
        return ans[end_node];
    }
}