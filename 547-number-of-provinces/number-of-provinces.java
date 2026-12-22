class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[]vis=new boolean[n];
       
        List<List<Integer>>list=new ArrayList<>();
        for(int i = 0; i < n; i++) {
        list.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<isConnected[i].length;j++){
                int val=isConnected[i][j];
                if(val==1&&i!=j){
                    list.get(i).add(j);
                }
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                dfs(list,vis,i);
                count++;
            }
        }
        return count;
    }
    public void dfs(List<List<Integer>>list,boolean[]vis,int parent){
        vis[parent]=true;

        for(int i=0;i<list.get(parent).size();i++){
            int child=list.get(parent).get(i);
            if(vis[child]==false){
                dfs(list,vis,child);
            }
        }
    }
}