import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class TwoDArrays {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println(arr.length);
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col]=s.nextInt();

            }


        }
        //output

        for(int[] rows: arr){
            System.out.println(Arrays.toString(rows));
        }
    }
}
