// // find the index

package Arrays;

// import patterns.star;

// public class Linearserch {

//     public static int Linearserch(int number[] ,int key){
//         for (int i=0;i<=number.length;i++){
//             if (number[i]==key){  //check to the index i
//                 return i;
//             }

//         }
//        return -1;

//     }
//     public static void main(String[] args) {
//         int number[]={1,5,8,10,12,15,4};
//         int key=10;
//         int index=Linearserch(number,key);
//         if(index==-1){
//             System.out.println("not found");
//         }else{
//             System.out.println("key is index:"+ index);
//         }

//     }
    
// }


// // lagrgest number 

//  package Arrays;

// import patterns.star;

// public class Linearserch {

//     public static int largest(int number[]){
//         int largest=Integer.MIN_VALUE;
        
//         for (int i=0;i<number.length;i++){
//             if (largest<number[i]){
//                 largest=number[i];
               
//             }

//         }
//        return largest;

//     }
//     public static void main(String[] args) {
//         int number[]={1,5,8,10,12,15,4};
        
//         System.out.println("this is largest number :"+largest(number));

//     }
    
// }

// // // Samllest number

public class LinearSearch {

    public static int Smallest(int number[]) {
        int Smallest = Integer.MAX_VALUE;  // Corrected line

        for (int i = 0; i < number.length; i++) {
            if (Smallest>number[i]) {
              Smallest = number[i];
            }
        }

        return Smallest;
    }

    public static void main(String[] args) {
        int number[] = {1, 5, 8, 10, 12, 15, 4};
        System.out.println("This is the Smallest number: " + Smallest(number));
    }
}
