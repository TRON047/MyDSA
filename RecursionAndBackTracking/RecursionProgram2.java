public class RecursionProgram2 {
    public static boolean pallindrome(String str,int start,int end){
        if(start >=end  ) return true;
        if(str.charAt(start) != str.charAt(end)) return false;

        return pallindrome(str,start+1,end-1);

    }

    static void main() {
        String str="ADANI";
        boolean result = pallindrome(str,0,str.length()-1);
        if(pallindrome(str,0,str.length()-1)){
            System.out.println("String is pallindrome");
        }else {
            System.out.println("String is not pallindrome");
        }

    }
}
