
import java.util.Scanner;

public class grade_ifelse {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("ENTER MARKS: ");
        int m = scr.nextInt();

        if(m>=90){
            System.out.println("A GRADE");
        }else if (m>=70 && m<90) {
            System.out.println("B GRADE");
        }else if(m>=50 && m<70){
            System.out.println("C GRADE");
        }else if(m>=35 && m<50){
            System.out.println("D GRADE");
        }else{
            System.out.println("FAIL");
        }
        
    }
    
}
