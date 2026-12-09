import java.util.HashSet;

public class Union {
    /*
    public static void main(String[] args) {
        int [] arr1 ={1,2,3,4,5};
        int [] arr2 ={4,5,6,7,8};

        HashSet<Integer>set= new HashSet<>();

        for(int num:arr1){
            set.add(num);
        }

        for(int num:arr2){
            set.add(num);
        }
        System.out.println("union of two arrays");
        for(int num:set){
            System.out.print(num+" ");
        }
    }
     */
    public static int [] isCombine(int [] arr1,int [] arr2){
        HashSet<Integer>set= new HashSet<>();
        HashSet<Integer>resultSet= new HashSet<>();

        for(int num:arr1){
            set.add(num);
        }
        for(int num:arr2){
            set.add(num);
        }
        //conversion of hashset into an array
        //set chya size cha array create kela;
        int [] result = new int [set.size()];
        int index =0;

        for(int output:set){
            result[index++]= output;
        }
        return result;
    }
    public static void main(String [] args){
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {4, 5, 6, 7, 8};

        int []answer = isCombine(arr1,arr2);
        for(int i=0;i< answer.length;i++){
            System.out.print(answer[i]+" ");
        }
    }




}