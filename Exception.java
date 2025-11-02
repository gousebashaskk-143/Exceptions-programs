//import java.util.Scanner;
public class Exception {
    public static void main(String [] args){
       // Scanner sc= new Scanner(System.in);
        int a =0;
        int b= 18;
       
        try {
             b=18/a;
        System.out.println(b);
        } catch (ArithmeticException e) {
             System.out.println("You cannot divide by zero");
        }
        System.out.println("Your program succesful");
    }
}
