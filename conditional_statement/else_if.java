// import java.util.Scanner;

// public class else_if {
//     public static void main(String args[]){

//         int age =15;

//         if (age>=18){
//             System.out.println("adult");
//         }
//         else if(age>13 && age<18){

//         System.out.println("tenneger");

//         }
//         else{
//             System.out.println("child");

//         }

//     }
    
// }

// import java.util.Scanner;

// public class else_if {
//     public static void main(String args[]){
//         Scanner sc =new Scanner (System.in);
//         System.out.println("enter your income in lakh :");

//         int income=sc.nextInt();
//         int tax;


//         if (income<500000){
//             System.out.println("you have to pay 0% tax");

//             tax =0;
//             System.out.println(tax);
//         }
//         else if(income>500000 && income<1000000){

//         System.out.println("you have to pay 12% tax");
//         tax =(int)(income*0.12);
//         System.out.println(tax);

//         }
//         else{
//             System.out.println("you have to pay 30% tax");
//             tax =(int)(income*0.3);
//             System.out.println(tax);


//         }

//     }
    
// }

import java.util.Scanner;

public class else_if {
    public static void main(String args[]){

        Scanner sc =new Scanner (System.in);
        System.out.println("enter the value a:");
        int a=sc.nextInt();
         System.out.println("enter the value b:");
        int b=sc.nextInt();
         System.out.println("enter the value c:");
        int c=sc.nextInt();
        

        if (a>b  || a>c){
            System.out.println(a);
        }
        
        else if(b>c){
            System.out.println(b);

        }
        else{
            System.out.println(c);

        }

    }
    
}