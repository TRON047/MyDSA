import java.util.ArrayList;

public class CounttheSqwithSumisKth {
    static void main() {
        int[] arr={1,2,1};
        int n=3;//only need if comppare i==n
        int sum=2;
        ArrayList<Integer> list =new ArrayList<>();
        int count =printSub(0,0,sum,arr,list);
        System.out.println(count);
    }

    private static int printSub(int i,int s,int sum,int[] arr, ArrayList<Integer> list){
        if(i==arr.length){

            //condition satisfied
            if(s==sum){
                return 1;
            }
            //condition not satisfied
            return 0;
        }

        //To pick
        list.add(arr[i]);
        s+=arr[i];
        int left =printSub(i+1,s,sum,arr,list);

        //Not to pick

        list.remove(list.size()-1);//or we can write list.removeLast()
        s-=arr[i];

        int right =printSub(i+1,s,sum,arr,list);

        return left+right;
    }
}
