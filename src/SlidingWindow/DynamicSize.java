package SlidingWindow;

public class DynamicSize {
    public static int variableSize(int[] arr, int target) {
        int i=0;
        int sum=0;
        int min = Integer.MAX_VALUE;

        for(int j=0;j<arr.length;j++){
            sum+= arr[j];

            while(sum>=target){
                int len = j-i+1;
                if(len<min){
                     min= len;
                }
                sum-= arr[i];
                i++;
            }
        }
        if(min ==Integer.MAX_VALUE){
            return 0;
        }
        else{
            return min;
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,3,1,2,4,3};
        int target = 7;

        System.out.println(variableSize(arr,target));

    }
}