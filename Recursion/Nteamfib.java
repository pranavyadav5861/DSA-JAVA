package Recursion;
import java.util.*;
public class Nteamfib {
    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        int fib1=fib(n-1);
        int fib2=fib(n-2);
        int fibn=fib1+fib2;
        return fibn;

    }
    public static List<Integer> fibList(int n){
        List<Integer> list = new ArrayList<>();
        for(int i=0; i<=n; i++){
            list.add(fib(i));
        }
        return list;
    }
    public static void main(String[] args) {
        int n = 5; // Change this value to get Fibonacci numbers up to n
        List<Integer> fibonacciNumbers = fibList(n);
        System.out.println("Fibonacci numbers up to " + n + ": " + fibonacciNumbers);
    }
    
}
