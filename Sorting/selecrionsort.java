package Sorting;

public class selecrionsort {
    public static void selectionsort(int arr[]){
        int n =arr.length;
        for(int i=0;i<n-1;i++){
          int  minpos=i;
          for(int j=i+1;j<n;j++){
            if(arr[minpos]>arr[j]){
                minpos=j;
            }
          }
            // swap
            int temp=arr[minpos];
            arr[minpos]=arr[i];
            arr[i]=temp;
        }
    }
    public static void printArray(int arr[]){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }

    public static void main(String[] args) {
         int arr[] = {1, 5, 7, 6, 3, 2, 4};
        selectionsort(arr);
        printArray(arr);;
    }
}