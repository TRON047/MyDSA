public class QuickSort {
    static void main() {
        int[] arr={4,6,2,5,7,9,1,3};
        int n=arr.length;
        quickSort(arr,0,n-1);
        for(int x:arr){
            System.out.print(x+ " ");
        }
        System.out.println();
    }

    private static void quickSort(int[] arr, int low, int high) {
        //condition for 1 element
        //base case
        if(low<high){
            int partIndex = partition(arr,low,high);
            quickSort(arr,low,partIndex-1);
            quickSort(arr,partIndex+1,high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        //take high element as pivot
        // Choose last element as pivot
        int pivot = arr[high];

        // Initialize i
        int i = low - 1;

        // Traverse from low to high-1
        for (int j = low; j < high; j++) {
            // If element <= pivot
            if (arr[j] <= pivot) {
                // Increment i and swap
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot in correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Return pivot index
        return i + 1;
    }

}
