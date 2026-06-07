import java.util.Scanner;

public class FibonacciNumber {

    public static int f(int n){
        if(n <=1 ) return n;
        int first =f(n-1);
        int last =f(n-2);
        return first+last;
    }
    static void main() {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num=sc.nextInt();
        int result=f(num);
        System.out.println("Fibonacci Number of "+num +" is " + result);


    }
}
