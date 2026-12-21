 package ARRAY;
import java.util.*;

public class InterSection {

    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int ans[] = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;

        for(int i = 0; i < nums1.length; i++) {
            int key = nums1[i];
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        for(int i = 0; i < nums2.length; i++) {
            int key = nums2[i];

            if(map.getOrDefault(key, 0) > 0) {
                ans[k] = key;
                k++;
                map.put(key, map.get(key) - 1);
            }
        }

        return Arrays.copyOf(ans, k);
    }
}