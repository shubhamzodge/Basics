import java.sql.SQLOutput;

public class Reverse {
//reverse elements in an array
    public static void isReverse(int [] arr){
        int first= 0,last= arr.length-1;

        while(first<last){
            int temp = arr[first];
            arr[first]= arr[last];
            arr[last]= temp;
            first++;
            last--;
        }
    }
    public static void main(String [] args){
        int []arr ={1,2,3,4,5,6};
        isReverse(arr);
        for(int num:arr){
            System.out.print(num +  " ");
        }
    }
}

