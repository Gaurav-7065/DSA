class Solution {
    public int[] findOrder(int V, int[][] pre) {
       List<List<Integer>>adj=new ArrayList<>();
       for(int i=0;i<V;i++){
        adj.add(new ArrayList<>());
       }
       int n=pre.length;
       for(int i=0;i<n;i++){
         int v=pre[i][0];
         int u=pre[i][1];
         adj.get(u).add(v);
       }

       int[]indegree=new int[V];
       
       for(int i=0;i<V;i++){
         for(int elem:adj.get(i)){
            indegree[elem]++;
         }
       }
       Queue<Integer>q=new LinkedList<>();
       for(int i=0;i<V;i++){
         if(indegree[i]==0){
            q.add(i);
         }
       }
       List<Integer>ans=new ArrayList<>();
       while(!q.isEmpty()){
          int node=q.poll();
          ans.add(node);

          for(int elem:adj.get(node)){
            indegree[elem]--;
            if(indegree[elem]==0){
                q.add(elem);
            }
          }

       }
       if(ans.size()!=V)return new int[0];
       int[]arr=new int[ans.size()];
       int idx=0;
       for(int i=0;i<ans.size();i++){
           arr[idx++]=ans.get(i);
       }

       return arr;
    }
}