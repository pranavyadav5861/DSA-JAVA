// package Arrays;

// public class subarraySum {
//     public static void subarraySum(int number[]){
//         int curnum=0;
//         int maxvalue=Integer.MIN_VALUE;

//         for(int i=0;i<number.length;i++){
//             int start=i;
//             for(int j=i;j<number.length;j++){
//                 int end =j;
//                  curnum=0;
//                 for(int k=start;k<=end;k++){

//                     curnum +=number[k];
                      
//                 }
//                 System.out.println(curnum);
//                 if(maxvalue<curnum){
//                     maxvalue=curnum;
//                 }
//             }   
                      
//         }
//         System.out.println("Max sum :"+ maxvalue);

//     }
//     public static void main(String[] args) {
//         int number[]={2,1,5,3,7};
//         subarraySum(number);
//     }
    
// }
 package Arrays;

public class subarraySum {
    public static void subarraysum(int number[]){
        int curunm=0;
        int maxvalue=Integer.MIN_VALUE;
        for(int i=0;i<number.length;i++){
            int start=i;
            for(int j=0;j<number.length;j++){
                int end=j;
                curunm=0;
                for(int k=start;k<=end;k++){
                    curunm+=number[k];


                }
                System.out.print(curunm);
                if(maxvalue<curunm){
                    maxvalue=curunm;
                }
                


            }
        }
        System.out.print("Sub array sum:"+maxvalue);

    }
    public static void main(String[] args) {
        int number[]={1,5,2,3,5,6,7,5,5,6,8};
        subarraysum(number);
        
    }
}

// public static void subarraySum(int number[]){
//     int curnum=0;
//     int maxvalue=Integer.MIN_VALUE;
//     for(int i=0;i<number.length;i++){
//         int start=i;
//         for(int j=i+1;j<number.length;j++){
//             int end=j;
//              curnum=0;
//             for(int k=start;k<end;k++){
//                 curnum+=number[k];
//             }
//               System.out.print(curnum);
//                 if(maxvalue<curnum){
//                     maxvalue=curnum;
//         }
//     }
   
// }
// }
