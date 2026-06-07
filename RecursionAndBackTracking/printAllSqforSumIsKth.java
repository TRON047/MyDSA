import java.util.ArrayList;

public class printAllSqforSumIsKth {
    static void main() {
        int[] arr={1,2,1,2};
        int n=3;//only need if comppare i==n
        int sum=4;
        ArrayList<Integer> list =new ArrayList<>();
        printSub(0,0,sum,arr,list);
    }

    private static void printSub(int i,int s,int sum,int[] arr, ArrayList<Integer> list){
        if(i==arr.length){
            if(s==sum) {
                System.out.println(list.toString());
            }
            return;
        }

        //To pick
        list.add(arr[i]);
        s+=arr[i];
        printSub(i+1,s,sum,arr,list);

        //Not to pick
        list.remove(list.size()-1);//or we can write list.removeLast()
        s-=arr[i];
        printSub(i+1,s,sum,arr,list);


    }
}
