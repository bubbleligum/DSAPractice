import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        String[] arr= new String[4];
        for(int i=0;i<arr.length;i++){
            arr[i]=s.next();
        }
        System.out.println(Arrays.toString(arr));


    }

    //Arrays of Objects

}