package Arrays;

public class RightRotateByOne {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k=3;
        rotatektime(arr,k);
         for(int e:arr){
            System.out.print(e+" ,");
        }

    }

    public static void rotateRightByOne(int[] arr) {
        int n = arr.length;
        int last = arr[n - 1];

        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = last;
    }
    public static void rotatektime(int arr[],int k){
        while(k>0){
            rotateRightByOne(arr);
            k--;
        }
    }
}
