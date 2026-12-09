import java.util.HashSet;

public class Intersection {
public static int [] isCommon(int []arr1,int [] arr2){
    HashSet<Integer>set= new HashSet<>();
    HashSet<Integer>resultSet= new HashSet<>();

    for(int num:arr1){
        set.add(num);
    }
    for(int result:arr2){
        if(set.contains(result)){
            resultSet.add(result);
        }
    }
    int [] finalResult = new int [resultSet.size()];
    int index =0;
    for(int num:resultSet){
        finalResult[index++]=num;
    }
    return finalResult;

}
public static void main(String [] args){
    int [] arr1={1,2,3,4,5,6};
    int [] arr2= {4,5,6,2,7};

    int [] answer= isCommon(arr1,arr2);
    for(int i=0;i< answer.length;i++){
        System.out.println(answer[i]+" ");
    }
}
}

