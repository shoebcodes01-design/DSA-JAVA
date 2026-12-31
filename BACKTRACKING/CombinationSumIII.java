package ARRAY.BACKTRACKING;

import java.util.ArrayList;
import java.util.List;

public class CombinationSumIII {
       static void solve(int nums[], List<List<Integer>> ans,
                      List<Integer> output, int index,
                      int count, int k, int n) {

        if (count == k) {
            if (n == 0) {
                ans.add(new ArrayList<>(output));
            }
            return;
        }

        if (index >= nums.length || n < 0) {
            return;
        }


        int currentValue = nums[index];

        output.add(currentValue);

        solve(nums, ans, output, index + 1,
              count + 1, k, n - currentValue);

        
        output.remove(output.size() - 1);

        
        solve(nums, ans, output, index + 1,
              count, k, n);
    }

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();

        int nums[] = {1,2,3,4,5,6,7,8,9};

        solve(nums, ans, output, 0, 0, k, n);

        return ans;
    }
    
}
