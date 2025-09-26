package Recursion;

public class BinaryString {
    public static void printBinarystring(int n,int lastspace,String str){
        if(n==0) {
            System.out.println(str);
            return;
        } 
        printBinarystring(n-1, 0, str+("0"));
        if(lastspace==0) {
            printBinarystring(n-1, 1, str+("1"));
        }
    }
    public static void main(String[] args) {
        printBinarystring(3, 0,"");
    }
    
}
