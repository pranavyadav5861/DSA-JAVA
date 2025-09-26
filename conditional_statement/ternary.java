// import java.util.Scanner;
// public class ternary {

//     public static void main(String args[]){

//         Scanner sc =new Scanner (System.in);
//         System.out.println("enter your marks:");
//         int marks =sc.nextInt();

//         String result=((marks>35)?"pass":"fail");
//         System.out.println(result);
//     }
// }



// switch case

import java.util.Scanner;

public class ternary {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the :A");
        int A =sc.nextInt();
        System.out.println("Enter the :B");
        int B =sc.nextInt();
        
        System.out.println("Enter the :operator");
        char operator =sc.next().charAt(0);

        switch(operator){

            case '+': System.out.println(A+B);
            break;
            case '-': System.out.println(A-B);
            break;
            case '*': System.out.println(A*B);
            break;

            default:System.out.println("Wrong opertor");
        }
    }
}