public class MaxOfArray {
    public static void main(String[] args) {
        int[] arr={1,5,32,4,3,2,1,3,333};
        System.out.println(maxElement(arr));
    }
    static int maxElement(int[] arr) {
        int max= arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(max<arr[i]){
               max=arr[i];
            }
        }
        return max;
    }
}
