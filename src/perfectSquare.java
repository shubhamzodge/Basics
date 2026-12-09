//find given num is perfect square
public class perfectSquare {
    public static boolean isPerfectSquare(long num){
        long first =0,last = num;
        while(first<=last){
            long mid = (first+(last-first)/2);
            long sqr = mid*mid;

            if(sqr==num){
                return true;
            }
            if(sqr<num){
                first =mid+1;
            }
            else{
                last=mid-1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isPerfectSquare(16));
    }
}