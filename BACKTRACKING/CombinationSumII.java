package ARRAY.BACKTRACKING;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumII {
     static void solve(int candidates[],List<List<Integer>>ans,List<Integer>output,int target,int index){
        if(target==0){
            ans.add(new ArrayList<>(output));
            return;
        }
       if(index >= candidates.length || target < 0){
        return;
         }
        int currentValue=candidates[index];
        output.add(currentValue);
        solve(candidates,ans,output,target-currentValue,index+1);
        output.remove(output.size()-1);
        while(index+1 < candidates.length && candidates[index] == candidates[index+1]) {
            index++;
        }
        solve(candidates,ans,output,target,index+1);
 }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort( candidates);
       List<List<Integer>>ans=new ArrayList<>();
        List<Integer>output=new ArrayList<>();
        int index=0;
        solve(candidates,ans,output,target,index);
        return ans;
      
    }
    
}
