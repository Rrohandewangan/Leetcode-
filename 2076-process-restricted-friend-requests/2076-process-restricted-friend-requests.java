class DisjointSet {
    ArrayList<Integer> parent = new ArrayList<>();
    ArrayList<Integer> size = new ArrayList<>();

    public DisjointSet(int n) {
        for(int i=0; i<n; i++) {
            parent.add(i);
            size.add(1);
        }
    }

    public int findUPar(int node) {
        if(node == parent.get(node)) return node;

        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp);

        return ulp;
    }

    public void unionBySize(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if(ulp_u == ulp_v) return;

        if(size.get(ulp_u) > size.get(ulp_v)) {
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
        else {
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_u) + size.get(ulp_v));
        }
    }
}
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        
        boolean[] ans = new boolean[requests.length];

        DisjointSet ds = new DisjointSet(n);

        for(int i=0; i < requests.length; i++) {
            
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = ds.findUPar(u);
            int pv = ds.findUPar(v);

            if(pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean canMerge = true;

            for(int[] it : restrictions) {

                int pa  = ds.findUPar(it[0]);
                int pb = ds.findUPar(it[1]);

                if((pu == pa && pv == pb) || (pu == pb && pv == pa)) {
                    canMerge = false;
                    break;
                }
            }

            if(canMerge) {
                ans[i] = true;
                ds.unionBySize(u, v);
            }
            else {
                ans[i] = false;
            }
        }
        return ans;
    }
}