import java.util.Arrays;

class BubbleSort {

    public static void bubbleSort(int[] arr) {

        int temp = 0;
        int arr_size = arr.length;

        for (int i = 0; i < arr_size; i++) {

            for (int j = 0; j < arr_size - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }

                
            }
            System.out.println(Arrays.toString(arr));
        }
        
    }

    public static void main(String[] args) {
        
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Original array: " + Arrays.toString(arr));
        System.out.println("------------------------------------");
        
        bubbleSort(arr);
        
        System.out.println("Sorted array: " + Arrays.toString(arr));
        

    }

}


// Output:

// Original array: [64, 34, 25, 12, 22, 11, 90]
// ------------------------------------
// [34, 25, 12, 22, 11, 64, 90]
// [25, 12, 22, 11, 34, 64, 90]
// [12, 22, 11, 25, 34, 64, 90]
// [12, 11, 22, 25, 34, 64, 90]
// [11, 12, 22, 25, 34, 64, 90]
// [11, 12, 22, 25, 34, 64, 90]
// [11, 12, 22, 25, 34, 64, 90]
// Sorted array: [11, 12, 22, 25, 34, 64, 90]

// Complexity:

// Time Complexity: O(n^2)
// Space Complexity: O(1)
