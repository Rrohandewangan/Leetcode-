class DisjointSet {
    ArrayList<Integer> parent  = new ArrayList<>();
    ArrayList<Integer> size = new ArrayList<>();

    public DisjointSet(int n) {
        for(int i=0; i<n; i++) {
            parent.add(i);
            size.add(1);
        }
    }

    public int findPar(int node) {
        if(node == parent.get(node)) {
            return node;
        }

        int ulp = findPar(parent.get(node));
        parent.set(node, ulp);

        return ulp;
    }

    public void unionBySize(int u, int v) {
        int ulp_u = findPar(u);
        int ulp_v = findPar(v);
        if(ulp_u == ulp_v) return;

        if(size.get(ulp_u) < size.get(ulp_v)) {
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_u) + size.get(ulp_v));
        }
        else {
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }
}

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
          int n = s.length();

          DisjointSet ds = new DisjointSet(n);

          for(List<Integer> pair : pairs) {
              int u = pair.get(0);
              int v = pair.get(1);

              ds.unionBySize(u, v);
          }

          HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();

          for(int i=0; i<n; i++) {

            int parent = ds.findPar(i);

            map.putIfAbsent(parent, new PriorityQueue<>());

            map.get(parent).offer(s.charAt(i));
          } 

          StringBuilder ans = new StringBuilder();

          for(int i=0; i<n; i++) {

            int parent = ds.findPar(i);

            char ch = map.get(parent).poll();

            ans.append(ch);
          }

          return ans.toString();
    }
}