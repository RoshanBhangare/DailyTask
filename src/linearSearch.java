public class linearSearch {

    void main(){
        int []arr ={1,6,8,9,4,2,3,0 };
        int target = 3;
        lenearSearch(arr, target);
    }
    static void lenearSearch( int arr[], int target){

        for(int i = 0; i < arr.length; i++ ){
            if (arr [i] == target){
                 IO.println("index is :"+i); // i = return index, arr[i] = give the present target value
            }

        }
        IO.println("target not found");
    }
}

