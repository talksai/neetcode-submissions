class Solution {
    public boolean canPartition(int[] nums) {
         int sum = Arrays.stream(nums).sum();
        if(sum % 2 ==1)
            return false;
        int target = sum/2;
        int index = nums.length;
        boolean[][] dp = new boolean[index+1][target+1];
        
        for (int i =0 ;i< index; i++){
            dp[i][0] = true; 
        }

         for (int i =1 ;i<= index; i++){
            for (int j =1 ;j<= target; j++){
                if(j>=nums[i-1]){
                    dp[i][j] =  dp[i-1][j-nums[i-1]] || dp[i-1][j] ;
                }else {
                    dp[i][j] =  dp[i-1][j] ;
                }
            }
        }
        return dp[index][target];
    }
}
