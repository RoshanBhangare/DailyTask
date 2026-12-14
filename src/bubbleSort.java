public class bubbleSort {
    public static void main (String []args) {
        int[] arr = {5, 66, 1, 21, 13, 14, 16,};
//        for(int i =0; i<arr.length;i++){
//            System.out.print(arr[i]+", ");
//        }
            for(int i = arr.length-1; i >= 1; i--){
                for (int j = 0; j < i; j++){
                    if(arr [j] > arr[j+1]){
                        int temp = arr [j+1];
                        arr [j+1] = arr[j];
                        arr [j] =temp;
                    }
                }

            }
        for(int i =0; i<arr.length;i++){
            System.out.print(arr[i]+", ");
        }
    }
}

