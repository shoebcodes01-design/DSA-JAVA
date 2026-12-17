package DP;

public class CoinChangeII {
      static int solve(int ammount ,int coins[],int index){
        if(ammount==0){
            return 1;
        }
        if(index>=coins.length){
            return 0;
        }
        if(ammount<0){
            return 0;
        }
        int includeAns=solve(ammount-coins[index],coins,index);
        int excludeAns=solve(ammount,coins,index+1);
        int finalAns=includeAns+excludeAns;
        return finalAns;
    }
    public static void main(String[] args){
        int coins[]={1,2,5};
        int index=0;
        int ammount =5;
        int way=solve(ammount,coins,index);
        System.out.println("the way :"+way);
    }
    
}
