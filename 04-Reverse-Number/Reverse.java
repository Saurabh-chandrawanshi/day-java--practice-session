import java.util.Scanner;

public class Reverse{
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter your number");
       int num = sc.nextInt();

       int reverse = 0;

        while(num != 0) {

            int digit = num % 10; // Last digit

            reverse = reverse * 10 + digit;

            num = num / 10;
        }
        System.out.println("your result is =" + reverse);
        sc.close();
   } 
}
