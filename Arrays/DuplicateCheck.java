package Arrays;

// // // import java.util.Scanner;

// // // public class oprationarray {
// // //     public static void main(String[] args) {
         
// // //         int marks[] = new int [50];
        
// // //         Scanner sc = new Scanner(System.in);

// // //         System.out.println("Enetr the marks:");
// // //         marks[0]=sc.nextInt();
// // //         marks[1]=sc.nextInt();
// // //         marks[2]=sc.nextInt();
        

// // //         System.out.println("phy:"+marks[0]);
// // //         System.out.println("chem:"+marks[1]);
// // //         System.out.println("math:"+marks[2]);

// // //         // change the marks

// // //         marks[2]=marks[2]+1;
// // //          System.out.println("math:"+marks[2]);

// // //     //   length of array
// // //      System.out.println("length os array:"+marks.length);


// // // //     }




//  public class DuplicateCheck{
//     public static boolean  DuplicateCheck(int num[]){
//       for(int i=0;i<num.length;i++){
//          for(int j=i+1;j<num.length;j++){
//             if(num[i]==num[j]){
//                return true;
//             }
//          }
//       }
//       return false;
//     }
//     public static void main(String[] args) {
//       int num[]={2,3,5,6,1};
//       System.out.println(DuplicateCheck( num));
//     }
//  }





 public class DuplicateCheck{
    public static int  DuplicateCheck(int num[]){
      int count=0;
      for(int i=0;i<num.length;i++){
         for(int j=i+1;j<num.length;j++){
            if(num[i]==num[j]){
               System.out.print(num[i]+" ");
               count++;
               break;
            }
         }
         if(count==2){
             break; // 2 dupicate value
         }
      }
      return count;
    }
    public static void main(String[] args) {
      int num[]={1,2,3,4,3,2,5,5};
      DuplicateCheck(num);
    }
 }