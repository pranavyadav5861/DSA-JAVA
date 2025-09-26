 package Loop_condition;
// import java.util.Scanner;
// public class do_while {
//     public static void main(String[] args) {
        
//         int counetr = 1;


//         do{
//             System.out.println("hello");
//             counetr++;
//         }
//         while(counetr<=10);
//     }
    
// }


//  number cout


// package Loop_condition;
// import java.util.Scanner;
// public class do_while {
//     public static void main(String[] args) {
        
//         int counetr = 1;

//         do{
//             System.out.println(counetr);
//             counetr++;
//         }
//         while(counetr<=10);
//     }
    
// }


//  import java.util.Scanner;

//  public class do_while{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter the prime number :");
//         int n=sc.nextInt();

//         if (n == 2){
//             System.out.println("n prime number");
//         }else{
//             boolean isprime=true;
//             for(int i=2;i<=n-1;i++){
//                 if(n % i == 0){
//                     isprime=false;
//                 }
//             }
//             if(isprime=true){
//                 System.out.println("true ");
//             }else{
//                 System.out.println("false ");
//             }
//                 }

//     }
// }


import java.util.*;
public class do_while {
    public static boolean isprime(int n){
        if(n==2){
            return true;
        }
        for(int i=2;i<n-1;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
     System.out.println(isprime(10));
    }


    
}


