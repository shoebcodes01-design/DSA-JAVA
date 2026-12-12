// Approach: Brute Force
// Logic: Correct
// Status: Time Limit Exceeded (TLE)
// Reason: Time complexity is too high.


public class ClimbStairs {
    
    public int climbStairs(int n) {
        //base case
        if(n==1){
            return 1;
        }
        if(n==2){
            return 2;
        }
        int ans= climbStairs( n-1) + climbStairs( n-2) ;
        return ans;
        
    }
}
    

