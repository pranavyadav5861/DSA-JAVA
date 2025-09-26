package Arrays;

public class missingvalue {
    public static int missingvalue(int arr[],int n ){

        int total=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }


        return total-sum;

    }
    public static void main(String[] args) {
        int arr[]={3,0,2,4};
        int n=4;

        System.out.println("missin value:"+missingvalue(arr, n));

    }

}
