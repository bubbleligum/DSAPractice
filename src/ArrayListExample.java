import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        ArrayList<Integer> Ages= new ArrayList<>(10 );
        Ages.add(3);
        Ages.add(4);
        Ages.add(3);
        System.out.println(Ages);
    }
}
