// package TowDArray;

// public class Queone  {
//     public static void main(String[] args) {
//         int array[][]={{4,7,8},{8,8,7}};
//         int count=0;
//         for(int i=0;i<array.length;i++){
//             for(int j=0;j<array[0].length;j++){
//                 if(array[i][j]==7){
//                     count++;
//                 }
//             }
//         }
//         System.out.println("count of count :"+count);
//     }
    
// }


// sum ?


// package TowDArray;

// public class Queone  {
//     public static void main(String[] args) {
//         int array[][]={{1,4,9},{11,4,3},{2,2,3}};
//         int sum=0;
//         for(int i=0;i<array.length;i++){
//             for(int j=0;j<array[0].length;j++){
//                 sum+=array[i][j];
//                 }
//             }
//               System.out.println("count of count :"+sum);
//         }
//     }
    

    // transpose matrix


    

package TowDArray;

public class Queone  {
    public static void main(String[] args) {

        int matrix[][]={{11,12,13},
                        {21,22,23}};

        int row=matrix.length;
        int col=matrix[0].length;

        int transpose[][]=new int[col][row];//Transposed matrix size is 3 x 2 (since original is 2 x 3).



        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
               transpose[j][i] = matrix[i][j];
            }
        }
        System.out.println("Transpose of the number:");
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }

    }
}
    






