class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int[] keys = new int[rooms.size()];

        // Queue<Integer> q = new LinkedList<>();
        // q.add(0);
        // keys[0] = 1;

        // while (!q.isEmpty()) {
        //     int front = q.poll();

        //     // System.out.println(front);

        //     for (int neigh : rooms.get(front)) {
        //         if (keys[neigh] != 1) {
        //             keys[neigh] = 1;
        //             q.add(neigh);
        //         }
        //     }
        // }

        DFS(rooms , keys , 0);
        
        for(int i = 0 ; i < keys.length ; i++){
            if(keys[i] != 1) return false;
        }

        return true;
    }

    static void DFS(List<List<Integer>> rooms , int[] keys , int src){
        keys[src] = 1;
        for(int i = 0 ; i < rooms.get(src).size() ;i++){
            if(keys[rooms.get(src).get(i)] != 1){
                DFS(rooms , keys , rooms.get(src).get(i));
            }
        }
    }
}