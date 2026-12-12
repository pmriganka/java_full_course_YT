
import java.util.Arrays;

class SelectionSort {

    public static void selectionSortMinIndex(int[] arr) {

        int minIndex=0;
        int size=arr.length;
        int temp=0;

        for(int i=0; i<size - 1; i++){

            minIndex = i;

            for(int j=i+1; j<size; j++){

                if(arr[j] < arr[minIndex]){

                    minIndex = j;

                }
                
            }
            System.out.println("Found new Min: " + arr[minIndex]);
            temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
           
        }


    }

    public static void selectionSortMaxIndex(int[] arr) {

        int maxIndex=0;
        int size=arr.length;
        int temp=0;

        for(int i=size - 1; i>0; i--){

            maxIndex = i;

            for(int j=i-1; j>=0; j--){

                if(arr[j] > arr[maxIndex]){

                    maxIndex = j;

                }
                
            }
            System.out.println("Found new max: " + arr[maxIndex]);
            temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
           
        }


    }




    public static void main(String[] args) {

        int[] arr = {64, 34, 25, 12, 22, 90, 88, 39};
        
        System.out.println("Original array: " + Arrays.toString(arr));
        System.out.println("------------------------------------");
        
         selectionSortMinIndex(arr);
        
        System.out.println("Sorted array with Min Index Approach: " + Arrays.toString(arr));

        int[] arr2 = {64, 34, 25, 12, 22, 90, 88, 39};
        System.out.println("------------------------------------");
        
        selectionSortMaxIndex(arr2);
        
        System.out.println("Sorted array with Max Index Approach: " + Arrays.toString(arr2));


        
    }


}