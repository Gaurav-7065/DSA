class Solution {
    public int minReorder(int n, int[][] connections) {
        List<List<int[]>>adj=new ArrayList<>();
        
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        
        for(int[]val:connections){
            int u=val[0];
            int v=val[1];
            adj.get(u).add(new int[]{v,1});
            adj.get(v).add(new int[]{u,0});
        }

        boolean[]vis=new boolean[n];
        
        return dfs(0,adj,vis);
        
    }
    private int dfs(int par,List<List<int[]>>adj,boolean[]vis){
        vis[par]=true;
        int count=0;

        for(int[]edj:adj.get(par)){
            int child=edj[0];
            int cost=edj[1];

            if(!vis[child]){
                count+=cost;
                count+=dfs(child,adj,vis);
            }
        }
        return count;
    }
}