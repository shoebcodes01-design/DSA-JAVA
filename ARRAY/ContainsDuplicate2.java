package ARRAY;

import java.util.HashMap;

public class ContainsDuplicate2 {
      public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int firstIndex=i;
                int seconIndex=map.get(nums[i]);
                int diff=firstIndex-seconIndex;
                if(diff<=k){
                    return true;
                }
            }
            
                map.put(nums[i],i);
            
        }
        return false;
    }
    
}
