class Solution {
    public int[][] findFarmland(int[][] land) {
        
        int n = land.length;
        int m = land[0].length;

        List<int[]> res = new ArrayList<>();

        int[][] dir = {
            {0, 1},
            {-1, 0},
            {1, 0},
            {0, -1}
        };

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {

                if(land[i][j] == 1) {

                    int minRow = i;
                    int minCol = j;
                    int maxRow = i;
                    int maxCol = j;

                    Queue<int[]> q = new LinkedList<>();

                    q.offer(new int[]{i, j});
                    land[i][j] = 0;

                    while(!q.isEmpty()) {

                        int[] cell = q.poll();

                        int row = cell[0];
                        int col = cell[1];

                        minRow = Math.min(minRow, row);
                        minCol = Math.min(minCol, col);

                        maxRow = Math.max(maxRow, row);
                        maxCol = Math.max(maxCol, col);

                        for(int[] d : dir) {

                            int nr = row + d[0];
                            int nc = col + d[1];

                            if(nr >= 0 && nr < n && nc >= 0 && nc < m && land[nr][nc] == 1) {

                                q.offer(new int[]{nr, nc});

                                land[nr][nc] = 0;
                            }
                        }
                    }

                    res.add(new int[]{minRow, minCol, maxRow, maxCol});
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}