class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
        HashMap<Integer , List<Integer>> mpp = new HashMap<>();

        for(int i = 0 ; i < roads.length ; i++){
            if(!mpp.containsKey(roads[i][0])){
                ArrayList<Integer> ls = new ArrayList<>();
                ls.add(roads[i][1]);
                mpp.put(roads[i][0] , ls);
            }
            else {
                mpp.get(roads[i][0]).add(roads[i][1]);
            }
            if(!mpp.containsKey(roads[i][1])){
                ArrayList<Integer> ls = new ArrayList<>();
                ls.add(roads[i][0]);
                mpp.put(roads[i][1] , ls);
            }
            else {
                mpp.get(roads[i][1]).add(roads[i][0]);
            }
        }

        // for(int i = 0; i < roads.length; i++) {
        //     int u = roads[i][0];
        //     int v = roads[i][1];

        //     mpp.putIfAbsent(u, new ArrayList<>());
        //     mpp.putIfAbsent(v, new ArrayList<>());

        //     mpp.get(u).add(v);
        //     mpp.get(v).add(u);
        // }        

        int[] degree = new int[n];

        for(int i = 0 ; i < roads.length ; i++){
            int u = roads[i][0];
            int v = roads[i][1];

            degree[u]++;
            degree[v]++;
        }

        int ans = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = i+1 ; j < n ; j++){
               int curr = degree[i] + degree[j];
               if(mpp.containsKey(i) && mpp.get(i).contains(j)) curr--;

               ans = Math.max( ans , curr); 
            }
        }

        return ans;
    }
}