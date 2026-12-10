package SlidingWindow;
//Given an array of positive integers nums and a positive integer target,
//return the minimal length of a subarray whose sum is greater than or equal to target.
//If there is no such subarray, return 0 instead
//Input: target = 7, nums = [2,3,1,2,4,3]
//Output: 2

public class Slide {
    public static int minSubArrayLen(int []nums,int target){
        int i=0,sum =0;
        int min =Integer.MAX_VALUE;
        for(int j=0;j<nums.length;j++){
            sum+=nums[j];
            while(sum>=target){
                int len = j-i+1;
                if(len<min){
                    min = len;
                }
                sum-= nums[i];
                i++;
            }
        }
    if(min ==Integer.MAX_VALUE) {
         return 0;
    } else{
    return min;

    }

    }
    public static void main(String [] args){
        int [] nums= {2,3,1,2,4,3};
        int target = 7;
        int find =minSubArrayLen(nums,target);

            System.out.println(find);
        }

    
}
