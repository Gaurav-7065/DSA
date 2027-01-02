class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>>list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        int m=edges.length;

        for(int i=0;i<m;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            list.get(u).add(v);
            list.get(v).add(u);
        }
        boolean[]vis=new boolean[n];
        int count=0;
        
        for(int i=0;i<n;i++){
            
            int[]arr=new int[2];
            if(!vis[i]){
                helper(list,vis,i,arr);
               
                int ver=arr[0];
                int te=arr[1];
                te/=2;

                if(te==ver*(ver-1)/2){
                    count++;
                }
            }
        }
        return count;
    }
    public void helper(List<List<Integer>>list,boolean[]vis,int par,int[]arr){
        arr[0]++;
        arr[1]=arr[1]+list.get(par).size();
        vis[par]=true;
        for(int i=0;i<list.get(par).size();i++){

            int child=list.get(par).get(i);
            if(!vis[child]){
                helper(list,vis,child,arr);
            }
           
        }
       
    }
}