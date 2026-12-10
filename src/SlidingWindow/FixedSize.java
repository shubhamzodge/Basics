package SlidingWindow;

public class FixedSize {
    public static int maxSumSubArray(int []arr,int k){
        int n = arr.length;

        if(n<k){
            System.out.println("Invalid input");
            return -1;
        }
        int WindowSum =0;
        int maxSum;

        //firstWindowSum
        for(int i=0;i<k;i++){
            WindowSum+= arr[i];
        }
        maxSum= WindowSum;

        //slide the window
        for(int i=k;i<n;i++){
            WindowSum+=arr[i]-arr[i-k];
            maxSum= Math.max(maxSum,WindowSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int [] arr ={2,1,5,1,3,2};
        int k =3;
        System.out.println(maxSumSubArray(arr,k));
    }
}
