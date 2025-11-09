
import java.util.Scanner;

public class factorial_whie {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("ENTER NO.: ");
        int n = scr.nextInt();
        int f = 1;

        while(n>0){
            f = f*n;
            n--;
        }
        System.out.println("FACTORIAL: "+f);
    }
    
}
