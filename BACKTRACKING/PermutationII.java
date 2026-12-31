package ARRAY.BACKTRACKING;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermutationII {
     static void solve(int[] nums, List<List<Integer>> ans,
                      List<Integer> output, boolean[] used) {

        if(output.size() == nums.length) {
            ans.add(new ArrayList<>(output));
            return;
        }

        for(int i = 0; i < nums.length; i++) {

            if(used[i]) {
                continue;
            }

            
            if(i > 0 && nums[i] == nums[i-1] && !used[i-1]) {
                continue;
            }

            output.add(nums[i]);
            used[i] = true;

            solve(nums, ans, output, used);

            used[i] = false;
            output.remove(output.size()-1);
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();

        boolean[] used = new boolean[nums.length];

        solve(nums, ans, output, used);

        return ans;
    }
    
}
