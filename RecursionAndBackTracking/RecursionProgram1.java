import java.util.Scanner;

public class RecursionProgram1 {
    public static void rev(int[] arr,int i){
        int n=arr.length;
        if(i>= (n/2)) return;

        int temp =arr[n-i-1];
        arr[n-i-1]=arr[i];
        arr[i]=temp;


        rev(arr ,i+1);
    }

    static void main() {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of array :");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("'Arrays are :");
        for (int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        rev(arr,0);

        for (int x : arr){
            System.out.print(x+" ");
        }
        sc.close();
    }
}
