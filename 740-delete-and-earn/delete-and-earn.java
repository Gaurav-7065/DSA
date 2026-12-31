class Solution {
    public int deleteAndEarn(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        int max=Integer.MIN_VALUE;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            max=Math.max(num,max);
        }   
        
        int[]dp=new int[max+1];
        
        for(int i=1;i<=max;i++){
            int take=i*map.getOrDefault(i,0);

            if(i>=2){
                take+=dp[i-2];
            }
            int notake=dp[i-1];
            dp[i]=Math.max(take,notake);
        }
        return dp[max];
    }
    
}