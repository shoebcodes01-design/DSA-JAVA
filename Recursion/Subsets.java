import java.util.ArrayList;
import java.util.List;

public class Subsets {
  
    static void getAllsubsequence(
        int nums[],
        int index,
        List<Integer> output,
        List<List<Integer>> ans
    ) {
        if (index >= nums.length) {
            ans.add(new ArrayList<>(output));
            return;
        } 
        output.add(nums[index]);

    getAllsubsequence(nums, index + 1, output, ans);

        
        output.remove(output.size() - 1);
         getAllsubsequence(nums, index+1, output, ans);        
    }

    public List<List<Integer>> subsets(int[] nums) {

        List<Integer> output = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        getAllsubsequence(nums, 0, output, ans);

        return ans;
    }
}
    

