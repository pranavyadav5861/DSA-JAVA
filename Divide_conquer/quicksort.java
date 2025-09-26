package Divide_conquer;

public class quicksort {
    public static void quickSort(int arr[], int si, int ei) {
        // base case
        if (si >= ei) {
            return;
        }
        // partitioning
        int pIndex = partition(arr, si, ei);
        // recursive calls
        quickSort(arr, si, pIndex - 1); // left part
        quickSort(arr, pIndex + 1, ei); // right part
    }
    public static int partition(int arr[],int si,int ei){
        int pivot=arr[ei];//last element as pivot
        int i=si-1;//index of smaller element

        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;            //jar 6<=8 aasel same rahanar 9<=8 aasel swap nahi karanr
                 //swap
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
            }
           
        }
          //swap
          i++;
            int temp=arr[ei];//pivot is last element
            arr[ei]=arr[i];
            arr[i]=temp;
            return i;
           
        
        

    }
    public static void printArray(int arr[]) {
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        quickSort(arr, 0, arr.length - 1);
        printArray(arr);
    
    }
}
