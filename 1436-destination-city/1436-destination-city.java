class Solution {
    public String destCity(List<List<String>> paths) {
        HashMap<String , String > mpp = new HashMap<>();

        String ans = paths.get(0).get(1);
        
        for(int i = 0 ; i < paths.size() ; i++){
            mpp.put(paths.get(i).get(0) , paths.get(i).get(1));
            // if(mpp.containsKey(ans)) ans = mpp.get(ans);
        }

        while(mpp.containsKey(ans)){
            ans = mpp.get(ans);
        }
        return ans;
    }
}