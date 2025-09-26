 package Arrays;

// public class Reversarray {
//     public static void Reversarray(int number[]){
//         int frist =0,last=number.length-1;

//         while (frist<last) {
//             // swap

//             int team=number[last];
//             number[last]=number[frist];
//             number[frist]=team;

//             frist++;
//             last--;

            
//         }
//     }
//     public static void main(String[] args) {
//         int number[]={2,3,4,5,6,7,8};
//         Reversarray(number);

//         for(int i=0;i<=number.length;i++){
//             System.out.print(number[i] + " ");
//         }
//         System.out.println();
//     }

    
// }


public class Reversarray{
    public static void Reversarray(int number[]){
        int first=0; int last=number.length-1;

        while(first<last){

            int team = number[last];
            number[last]=number[first];
            number[first]=team;

            first++;
            last--;


        }
    }
    public static void main(String[] args) {
        int number[]={1,2,5,8,9,4};
        Reversarray(number);
        for(int i=0;i<=number.length;i++){
            System.out.print(number[i]+" ");
        }
         System.out.println();
    }
   
}