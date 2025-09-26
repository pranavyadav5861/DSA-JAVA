// package Recursion;

// public class firstoccurence {
//     public static int firstoccurence(int arr[],int key,int i ){
//         if(i==arr.length){
//             return -1; // key not found
//         }
//         if(arr[i]==key){
//             return i; // return the index of the first occurrence
//         }
//         return firstoccurence(arr, key, i + 1); // recursive call
//     }
//     public static void main(String[] args) {
//         int arr[] = {1, 2, 3, 4, 5, 3, 6};
//         int key = 3;
//        System.out.println(firstoccurence(arr, 3, 0)); // start from index 0
//         }
//     }
    



package Recursion;

public class firstoccurence {
    public static int firstoccurence(int arr[],int key,int i ){
        if(i==arr.length){
            return -1; // key not found
        }
        if(arr[i]==key){
            System.out.println(i+"");// return the index of the first occurrence
        }
        return firstoccurence(arr, key, i + 1); // recursive call
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 3, 6};
        int key = 3;
        firstoccurence(arr, key, 0);
    }
    }
    


