class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int n=days.length;
        int[]dp=new int[n+1];
        dp[n]=0;
        for(int i=n-1;i>=0;i--){
            int next1=i;

            while(next1<n&&days[next1]<1+days[i]){
                next1++;
            }

            int next7=i;
            while(next7<n&&days[next7]<7+days[i]){
                next7++;
            }
            int next30=i;
            while(next30<n&&days[next30]<30+days[i]){
                next30++;
            }

            int cost1=costs[0]+dp[next1];
            int cost2=costs[1]+dp[next7];
            int cost3=costs[2]+dp[next30];

            dp[i]=Math.min(cost1,Math.min(cost2,cost3));

        }
        return dp[0];
    }
}