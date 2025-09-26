package Divide_conquer;

public class MergeSort {
    public static void mergeSort(int arr[],int si,int ei){
        //base case
        if(si>=ei) {
            return;
        }
        //Kaam
        int mid=si+(ei-si)/2;//mid point
        mergeSort(arr, si, mid);//left part
        mergeSort(arr, mid+1, ei);//right part
        merge(arr, si, mid, ei);//merge both parts
    }
    public static void merge(int arr[],int si,int mid,int ei){
        //left(0,3)=4 right(4,6)=3 index
        
        int temp[]=new int[ei-si+1];//temporary array

        int i=si;//left part 
        int j=mid+1;//right part 
        int k=0;//temp array index
        while (i<=mid && j<=ei) {
            if(arr[i]< arr[j]){//compare and merge
                temp[k]=arr[i];//store in temp
                i++;    
            }
            else{
                temp[k]=arr[j];//store in temp
                j++;
            }
            k++;
            
        }//left \part
        while (i<=mid) {
            temp[k++]=arr[i++];//copy remaining left part
            
        }//right part
         while (j<=ei) {
            temp[k++]=arr[j++];//copy remaining left part
            
        }
        //copy temp to original array
        for( k=0,i=si;k<temp.length;k++,i++){
            arr[i]=temp[k];//copy temp to original array
        }
    }
        public static void printArray(int arr[]){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={6,3,9,5,2,8};
        mergeSort(arr, 0, arr.length-1);
        printArray(arr);
    }
}