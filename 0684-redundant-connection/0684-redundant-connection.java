class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i <= n ; i++){
            ArrayList<Integer> row = new ArrayList<>();
            adj.add(row);
        }
        
        for(int[] edge : edges){
        boolean[] vis = new boolean[n+1];
            int u = edge[0];
            int v = edge[1];

            if(dfs(adj , u ,v , vis)){
               return edge;
            }

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[2];
    }
    // static boolean isCyclic(ArrayList<ArrayList<Integer>> adj , int src , int[] parent ,int[] ans){
    //     // boolean flag = false;
    //     for(int neigh : adj.get(src)){
    //         if(parent[src] == neigh) continue;

    //         else if(parent[neigh] == -1){
    //             parent[neigh] = src;
    //             flag = isCyclic(adj, neigh , parent , ans);
    //             if(flag){
    //                 ans[0] = src;
    //                 ans[1] = neigh;
    //                 return true;
    //             }
    //         }
    //         else return true;
    //     }
    // return flag;
    // }
    static boolean dfs(ArrayList<ArrayList<Integer>> adj , int src , int des , boolean[] vis){
        if(src == des) return true;
        vis[src] = true;
        boolean ans = false; 
        for(int neigh : adj.get(src)){
            if(!vis[neigh]){
                ans = dfs(adj , neigh , des , vis);
                if(ans) return ans;
            }
        }
        return ans;
    }
}