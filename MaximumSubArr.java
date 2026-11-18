public class MaximumSubArr {
    public static void main(String[] args){
        int arr[]={-2,1,-3,4,2,1,-5,4};
        int sum=0;
        int mxaSum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            if(sum>mxaSum){
                mxaSum=sum;

            }
            if(sum<0){
                sum=0;
            }
        }
        System.out.println(mxaSum);
    }
}