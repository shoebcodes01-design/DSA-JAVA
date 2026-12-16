public class HouseRobber {

 static int solve(int nums[],int index){
        if(index>=nums.length){
            return 0;
        }
        int includeAns=nums[index]+solve(nums,index+2);
        int execludeAns=0+solve(nums,index+1);
         int finalAns=Math.max(includeAns,execludeAns);
         return finalAns;

    }
    public static void main(String[] args){
        int nums[]={1,7,9,3};
        int index=0;
        int ans=solve(nums,index);
        System.out.println(ans);


    }
    
}
