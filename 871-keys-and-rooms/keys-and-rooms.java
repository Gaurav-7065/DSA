class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean[]vis=new boolean[n];

      
        Queue<Integer>q=new LinkedList<>();
        q.add(0);
        vis[0]=true;

        while(!q.isEmpty()){
            int par=q.poll();
            for(int i=0;i<rooms.get(par).size();i++){
                int child=rooms.get(par).get(i);
                if(!vis[child]){
                    q.add(child);
                    vis[child]=true;
                }
            }
        }

        for(int i=0;i<n;i++){
            if(!vis[i]){
                return false;
            }
        }
        return true;
    }
    
}