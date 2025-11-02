
import java.util.Scanner;

public class program {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a number: ");
      int year = sc.nextInt();
      if (year % 400 == 0){
        System.out.println("IS a Leap year");
      }
        else if (year % 4 == 0 && year % 100 !=0){
            System.out.println("Is a leap year");
      
            } else{
            System.out.println("Not A leap year");
        }

      }
  }

