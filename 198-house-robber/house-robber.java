class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int []dp=new int[n];
        dp[n-1]=nums[n-1];
        if(n-2>=0){
           dp[n-2]=Math.max(nums[n-2],nums[n-1]);
        }
        for(int i=n-3;i>=0;i--){
            if(i+2<n){
                dp[i]=Math.max(nums[i]+dp[i+2],dp[i+1]);
            }
            
        }
        return dp[0];
    }
    // public int helper(int[]nums,int[]dp,int idx){
    //     if(idx>=nums.length){
    //         return 0;
    //     }
    //     if(dp[idx]!=-1){
    //         return dp[idx];
    //     }
    //     int l=helper(nums,dp,idx+1);
    //     int r=helper(nums,dp,idx+2)+nums[idx];
    //     dp[idx]=Math.max(l,r);
    //     return dp[idx];
    // }
}