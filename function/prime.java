// package function;

// public class prime {

//     public static boolean isprime(int n){

//         if(n==2){
//             return true;
//         }
//         for (int i=2;i<=n-1;i++){
//             if(n % i ==0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String[] args) {
//         System.out.println(isprime(12));
//     }
    
// }


// Range of prime 

// package function;

// public class prime {
//     public static boolean isprime(int n){
//         if (n==2){
//             return true;
//         }
//         for(int i=2;i<=n-1;i++){
//             if(n % i ==0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void primeInRange(int n){

//         for( int i=2;i<=n;i++){
//             if(isprime(i)){
//                 System.out.println(i+" ");
//             }
//         }
//        System.out.println(" ");
//         }
//          public static void main (String []args){
//             primeInRange(20);
//     }

    
// }


package function;

public class prime{
    public static boolean isprime(int n){
        if(n==2){
            return true;
        }
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void isprimeInrange(int n){
        for(int i=2;i<=n-1;i++){
            if(isprime(i)){
                System.out.println(i+" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        isprimeInrange(20);
    }
}