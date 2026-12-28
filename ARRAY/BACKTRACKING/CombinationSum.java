package ARRAY.BACKTRACKING;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
      static void solve(int candidates[],List<List<Integer>>ans,List<Integer>output,int target,int index){
        if(target==0){
            ans.add(new ArrayList<>(output));
            return;
        }
        if(index>=candidates.length){
            return;
        }
        if(target<0){
            return;
        }
        int currentValue=candidates[index];
        output.add(currentValue);
        solve(candidates,ans,output,target-currentValue,index);
        output.remove(output.size()-1);
        solve(candidates,ans,output,target,index+1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>output=new ArrayList<>();
        int index=0;
        solve(candidates,ans,output,target,index);
        return ans;
        
    }
    
}
