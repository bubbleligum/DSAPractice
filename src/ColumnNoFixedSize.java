import java.util.Arrays;

public class ColumnNoFixedSize {
    public static void main(String[] args) {
        int[][] arr={
                {1,24,5},
                {2,23},
                {33,2,4}

        };
        for(int row=0;row< arr.length;row++){
            for(int col=0;col<arr[row].length;col++) {
                System.out.print((arr[row][col])+ " ");
            }
            System.out.println();
        }
    }
}

