class Solution {
    public int countGoodArrays(int[] nums) {
        int n=nums.length;
        int MOD=1000000007;

        long[] dp=new long[102];

        for(int j=1;j<=nums[0];j++){
            dp[j]=1;
        }

        for(int i=1;i<n;i++){
            long [] temp=new long[102];

            for(int j=1;j<=nums[i];j++){
                temp[j]=(dp[j-1]+dp[j]+dp[j+1])%MOD;
            }

            dp=temp;
        }

        long ans=0;

        for(int j=1;j<=nums[n-1];j++){
            ans=(ans+dp[j])%MOD;
        }

        return (int)ans;
    }
}