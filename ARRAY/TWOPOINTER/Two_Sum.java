package ARRAY.TWOPOINTER;

public class Two_Sum {
     public int[] twoSum(int[] numbers, int target) {
        int s=0;
        int e=numbers.length-1;
        int ans[]=new int [2];
        int i=0;
        while(s<e){
            int sum=numbers[s]+numbers[e];
            if(sum==target){
                ans[i]=s+1;
                ans[i+1]=e+1;
                return ans;
                
            }
            if(sum>target){
                e--;
            }else{
                s++;
            }
        }
        return ans;
    }
    
}
