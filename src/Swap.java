import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {
        int[] arr={1,2,5,67,3};

        reverse(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void reverse(int arr[],int start,int end){
        while(start<end){
            swap(arr, start, end);
            start=start+1;
            end=end-1;
        }

    }

    static void swap(int arr[],int index1,int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }

}
