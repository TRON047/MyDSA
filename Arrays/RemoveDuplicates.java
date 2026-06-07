public class RemoveDuplicates {

    public static int removeDupes(int[] a) {
        if(a.length ==0) return 0;

        int start=0;
        for (int i=1;i<a.length;i++) {
            if (a[i] != a[start]) {
                start++;
                a[start] = a[i];
            }
        }
        return start+1;
    }

    public static int removeduoes2(int[] arr){
        if(arr.length ==0)return 0;

        int end=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == arr[end]){
                end++;
                arr[end]=arr[i];
            }
        }
        return end;
    }


    static void main() {
        int[] arr = {1, 1, 1, 1, 2, 2, 3, 4, 5, 5, 6, 6,};
        System.out.println("remove element");
        int k=removeDupes(arr);
        for (int x=0;x<k;x++){
            System.out.print(arr[x]+" ");
        }
    }
}
