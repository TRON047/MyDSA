import java.util.ArrayList;

public class PrintSubsequence {
    static void main() {
        int[] arr={3,1,2};
        ArrayList<Integer> list =new ArrayList<>();
        printSub(0,arr,list);
    }

    private static void printSub(int i,int[] arr, ArrayList<Integer> list){
        if(i==arr.length){
            System.out.println(list.toString());
            return;
        }

        //To pick
        list.add(arr[i]);
        printSub(i+1,arr,list);

        //Not to pick

        list.remove(list.size()-1);//or we can write list.removeLast()
        printSub(i+1,arr,list);

    }
}
