package ARRAY.HashSet;

import java.util.HashSet;

public class LongestConsecutiveSequence {
     public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        int maxCount = 0;

        for(int num : set){

            if(!set.contains(num - 1)){

                int count = 1;
                int current = num;

                while(set.contains(current + 1)){
                    count++;
                    current++;
                }

                maxCount = Math.max(maxCount, count);
            }
        }

        return maxCount;
    }
    
}
