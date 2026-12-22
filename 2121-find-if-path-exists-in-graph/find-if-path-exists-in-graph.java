class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>>list=new ArrayList<>();
       int n1=edges.length;
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
       
        for(int i=0;i<n1;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            list.get(u).add(v);
            list.get(v).add(u);
        }
        boolean[]vis=new boolean[n];
        dfs(list,source,vis);
        return vis[destination];
    }
    public void dfs(List<List<Integer>>adjlist,int src,boolean[]vis){
        vis[src]=true;
        for(int i=0;i<adjlist.get(src).size();i++){
            int neighbour=adjlist.get(src).get(i);
            if(vis[neighbour]==false){
                dfs(adjlist,neighbour,vis);
            }
        }
    }
}