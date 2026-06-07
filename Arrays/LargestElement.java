public class LargestElement {

    static void main() {
        int[] arr={2,4,5,8,2,10,6,8};
        System.out.println("Largest Element is :"+largest(arr));

        System.out.println("Second largest Element is :"+ secondLargest(arr));
    }


    public static int largest(int[] arr){
        int larg=arr[0];
        for (int i=0;i<arr.length;i++){
            if(arr[i]>larg){
                larg =arr[i];
            }
        }
        return larg;
    }
    public static int secondLargest(int[] arr){
        int larg=Integer.MIN_VALUE;
        int seclarg= Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            if(arr[i]>larg){
                seclarg =larg;
                larg= arr[i];
            }else if(arr[i]<larg){
                seclarg=arr[i];
            }
        }
        return seclarg;
    }
}
