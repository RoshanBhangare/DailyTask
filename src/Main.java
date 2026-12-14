import java.util.*;

public class Main{
    public static void main(String []args){
        //Count of add/even number
        int arr[] = {1, 2, 3, 4, 5, 6, 7};

        int n = arr.length;
        int count =0;
        for (int i =0; i < n; i++){
            int x =  arr[i];
            if(x % 2 == 0){
                count++;
            }

        }
        System.out.println(count);
    }

}


