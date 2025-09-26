package TowDArray;

public class Diagonal {
    
    public static int Diagonalsum(int matrix [][]){

        int sum =0;

        for (int i=0;i<matrix.length;i++){// Primary diagonal
           for(int j=0;j<matrix.length;j++){
            if(i==j){
                sum+=matrix[i][j];

            }else if(i+j == matrix.length-1){//secondary diagonal
                sum+=matrix[i][j];
            }

            }
            
           }
           return sum;
        }
        public static void main(String[] args) {
            int matrix[][]={{1,2,3,4},
                            {0,2,3,5},
                            {1,2,3,4}};
        
        System.out.println(Diagonalsum(matrix));
        }
    }

