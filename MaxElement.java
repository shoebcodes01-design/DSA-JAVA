// Find maxElement in arr using Recurrsion concept
public class MaxElement {
    static int  maxEle(int arr[],int i,int maxi){
        if(i>=arr.length){
            return maxi ;
        }
        if(arr[i]>maxi){
            maxi=arr[i];
        }
        return maxEle(arr,i+1,maxi);



    }
    public static void main(String[] args){
        int arr[]={10,20,30,40,50,60};
        int n=arr.length-1;
        int max=Integer.MIN_VALUE;


        System.out.println(maxEle(arr,0,max));



    }
    
}
