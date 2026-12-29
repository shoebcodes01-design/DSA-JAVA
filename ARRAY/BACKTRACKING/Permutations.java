package ARRAY.BACKTRACKING;

import java.util.ArrayList;
import java.util.List;

public class Permutations { 
     static void solve(int nums[], List<List<Integer>> ans,
     List<Integer> output, boolean used[]) {

        if(output.size() == nums.length) {
            ans.add(new ArrayList<>(output));
            return;
        }

        for(int i = 0; i < nums.length; i++) {

            if(!used[i]) {
                output.add(nums[i]);
                used[i] = true;

                solve(nums, ans, output, used);

                output.remove(output.size() - 1);
                used[i] = false;
            }
        }
    } 

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean used[] = new boolean[nums.length];

        solve(nums, ans, new ArrayList<>(), used);

        return ans;
    } 
    
}
