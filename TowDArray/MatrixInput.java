 package TowDArray;

// import java.util.Scanner;

// public class matrix{
//     public static boolean serach(int matrix[][],int key){
//         int n=matrix.length;
//         int m=matrix.length;

//         for(int i=0;i<n;i++){
//             for(int j=0;j<n;j++){
//                 if(matrix[i][j]==key){
//                     System.out.println("matrix serach:("+ i +","+j +")");
//                     return true;
//                 }
//             }
//         }
//         return false;

//     }
//     public static void main(String[] args) {
//         int matrix[][] = new int[3][3];
//         int n = matrix.length;
//         int m = matrix.length;

//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter 9 numbers to fill the 3x3 matrix:");
        

//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 matrix[i][j] = sc.nextInt();
//             }
//         }
         
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//          serach(matrix, 5);

//     }
//  }

import java.util.Scanner;

public class MatrixInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take matrix size from user
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        // Create a 2D array
        int[][] matrix = new int[rows][cols];

        // Input elements from user
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element at (" + i + "," + j + "): ");
                matrix[i][j] = sc.nextInt();
            }
        }

        // Print the matrix
        System.out.println("\nThe matrix is:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // new line after each row
        }

        sc.close(); // close the scanner
    }
}

