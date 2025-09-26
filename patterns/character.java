// package patterns;
// import java.util.*;
// public class character {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner (System.in);
//         System.out.println("enter your number:");
//         int n=sc.nextInt();
//         char ch = 'A';

//         for(int i=1;i<=n;i++){ 
//             for(int j=1;j<=i;j++){
//                 System.out.print(ch);
//                 ch++;
//             }
//             System.out.println();

//         }


//     }

// }



// // FLOYDS TRIANGLE



// package patterns;
// import java.util.*;
// public class character {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner (System.in);
//         System.out.println("enter your number:");
//         int n=sc.nextInt();
//         char num = '1';

//         for(int i=1;i<=n;i++){ 
//             for(int j=1;j<=i;j++){
//                 System.out.print(num);
//                 num++;
//             }
//             System.out.println();

//         }


//     }

//  }



package patterns;
import java.util.*;
public class character {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("enter your number:");
        int n=sc.nextInt();

        for(int i=1;i<=n;i++){ 
            for(int j=1;j<=(n-i);j++){
                System.out.print("  ");
                
            }
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
             System.out.println();
            

        }


    }
    
}




// 0-1 Triangle


// package patterns;
// import java.util.*;
// public class character {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner (System.in);
//         System.out.println("enter your number:");
//         int n=sc.nextInt();
    
//         for(int i=1;i<=n;i++){ 
//             for(int j=1;j<=i;j++){

//                 if((i+j) % 2== 0){
//                     System.out.print("1");

//                 }else{
//                     System.out.print("0");
//                 }

//             }
//             System.out.println();

//     }

//     }
// }
