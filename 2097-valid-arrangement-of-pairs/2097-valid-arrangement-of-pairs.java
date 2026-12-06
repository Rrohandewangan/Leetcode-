class Solution {
    ArrayList<Integer> res = new ArrayList<>();

    private void dfs(int node, Map<Integer, List<Integer>> adj) {
        
        while(!adj.get(node).isEmpty()) {
            int next = adj.get(node).remove(0);
            dfs(next, adj);
        }
        res.add(node);
    }

    public int[][] validArrangement(int[][] pairs) {
        
        HashMap<Integer, List<Integer>> adj = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        for(int[] pair : pairs) {
            int u = pair[0];
            int v  = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            adj.computeIfAbsent(v, k -> new ArrayList<>());

            // Degree Difference 
            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for(int node : degree.keySet()) {
           if(degree.get(node) == 1) {
              start = node;
              break;
           }
        }

        // Hierholzer's Algorithm
        dfs(start, adj);

        Collections.reverse(res);

       // convet res list -> 2D array
       int n = pairs.length;
       int[][] ans = new int[n][2];

       for(int i=0; i<n; i++) {

         ans[i][0] = res.get(i);
         ans[i][1] = res.get(i + 1);
       }

       return ans;

    }
}