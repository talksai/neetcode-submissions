class Solution {
     public boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if(sum % 2 ==1)
            return false;
        int target = sum/2;
        dp = new Boolean[nums.length+1][target+1];
        return canPartition(nums,target, nums.length);
    }
    Boolean[][] dp;
    public boolean canPartition(int[] nums, int target, int index) {
        if(target==0)
            return true;
        if(index==0)
            return false;
        if(dp[index][target]!=null)
            return dp[index][target];
        int val = nums[index-1];
        if(target >= val){
            dp[index][target]= canPartition(nums,target-val,index-1) || canPartition(nums,target,index-1);
        }else {
            dp[index][target] = canPartition(nums,target,index-1);
        }
        return dp[index][target];

    }
}
