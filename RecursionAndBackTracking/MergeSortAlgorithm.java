import java.util.ArrayList;
import java.util.List;

public class MergeSortAlgorithm {


    static void main() {
        int[] arr={5,3,1,4,6,2};
        int n=arr.length;
        mergeSort(arr,0,arr.length-1);

        for(int x: arr){
            System.out.print(x + " ");
        }
        System.out.println();


    }

    private static void mergeSort(int[] arr, int low, int high) {

        if(low>=high)return;

        int mid=(high+low)/2;

        //sort left half
        mergeSort(arr, low, mid);

        //sort right half
        mergeSort(arr, mid+1, high);

        merger(arr,low,mid,high);
    }

    private static void merger(int[] arr, int low, int mid, int high) {

        //create temp array
        List<Integer> list=new ArrayList<>();
        //we took 1st array low value as left
        int left=low;

        //we too 2nd array mid+1 value as right
        int right=mid+1;

        //comparing those element and merge

        while(left<=mid && right <=high){
            if(arr[left]<=arr[right]){
                list.add(arr[left++]);
            }else {
                list.add(arr[right++]);
            }
        }

        //add the left remaining element
        while (left<=mid){
            list.add(arr[left++]);
        }
        //add right remaining element
        while (right <= high){
            list.add(arr[right++]);
        }


        for(int i=low;i<=high;i++){
            arr[i]=list.get(i-low);
        }
    }
}

