
import java.util.Scanner;

public class table_ForLoop {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        int t = scr.nextInt();
        for (int i = 1; i <=10; i++) {
            System.out.println(t + " * " + i + " = " + (t*i));
        }
    }
}
