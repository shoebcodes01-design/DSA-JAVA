package DP;
import java.util.Arrays;

public class Partition_equal_subset_sum {
    




    static boolean solve(int nums[], int target, int index, int dp[][]){

        if(target == 0){
            return true;
        }

        if(index >= nums.length || target < 0){
            return false;
        }

        if(dp[index][target] != -1){
            return dp[index][target] == 1;
        }

        boolean includeAns = solve(nums, target-nums[index], index+1, dp);

        boolean excludeAns = solve(nums, target, index+1, dp);

        dp[index][target] = (includeAns || excludeAns) ? 1 : 0;

        return dp[index][target] == 1;
    }

    public boolean canPartition(int[] nums) {

        int sum = 0;

        for(int v : nums){
            sum += v;
        }

        if(sum % 2 != 0){
            return false;
        }

        int target = sum/2;

        int dp[][] = new int[nums.length][target+1];

        for(int i=0; i<nums.length; i++){
            Arrays.fill(dp[i], -1);
        }

        return solve(nums, target, 0, dp);
    }
}
    

