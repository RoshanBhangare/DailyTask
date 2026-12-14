public class selectionSort {
    public  static void main(String []args){
        int []arr= {5, 66, 1, 21, 13, 14, 16,};
        for(int i =0; i<arr.length;i++){
            System.out.print(arr[i]+", ");
        }
        int n = arr.length;
        for(int i = 0; i <n-1;i++){
            int min =i;
            for(int j =i+1; j<n-1;j++){
                if (arr[j] < arr[min]) {
                    min = j;

                }
            }
            int temp = arr [min];
            arr [min] = arr[i];
            arr [i] =temp;
        }
        System.out.println( );

        for(int i =0; i<arr.length;i++){
            System.out.print(arr[i]+", ");
        }
    }
}
