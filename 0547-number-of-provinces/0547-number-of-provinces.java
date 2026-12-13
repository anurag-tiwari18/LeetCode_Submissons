class Solution {
    public int findCircleNum(int[][] isConnected) {

        // List<List<Integer>> Adj = new ArrayList<>();

        // for (int i = 0; i <= isConnected.length; i++) {
        //     List<Integer> row = new ArrayList<>();
        //     Adj.add(row);
        // }

        // for (int i = 0; i < isConnected.length; i++) {
        //     for (int j = 0; j < isConnected[i].length; j++) {
        //         if (i != j && isConnected[i][j] == 1) {
        //             Adj.get(i).add(j);
        //             Adj.get(j).add(i);
        //         }
        //     }
        // }

        int[] visited = new int[isConnected.length];
        int ans = 0;

        for (int i = 0; i < visited.length; i++) {
            if (visited[i] != 1) {
                BFS(isConnected, visited, i);
                // BFS(Adj, visited, i);
                ans++;
            }
        }

        return ans;

    }

    static void BFS(int[][] AdjMat, int[] visited, int src) {

        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        visited[src] = 1;

        while (!q.isEmpty()) {
            int front = q.poll();

            // System.out.println(front);
            
                for(int j = 0 ; j< AdjMat[front].length ;j++){
                    if(front != j && AdjMat[front][j] == 1){
                        if(visited[j] != 1){
                            visited[j] = 1;
                            q.add(j);
                        }
                    }
            }

            //this is Wrong
            // for(int neigh : AdjMat[front]){
            //     if( neigh != front && neigh == 1 && visited[neigh] != 1){
            //         visited[neigh] = 1;
            //         q.add(neigh);
            //     }
            // }
        }
    }
    // static void BFS(List<List<Integer>> AdjLs, int[] visited, int src) {

    //     Queue<Integer> q = new LinkedList<>();
    //     q.add(src);
    //     visited[src] = 1;

    //     while (!q.isEmpty()) {
    //         int front = q.poll();

    //         // System.out.println(front);

    //         for (int neigh : AdjLs.get(front)) {
    //             if (visited[neigh] != 1) {
    //                 visited[neigh] = 1;
    //                 q.add(neigh);
    //             }
    //         }
    //     }
    // }
}