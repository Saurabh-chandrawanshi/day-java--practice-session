import java.util.Scanner;

public class sum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number");
        int n = sc.nextInt();

        // logical part
        int sumNum = 0;
        for(int i = 0 ; i <= n; i++){
            sumNum = sumNum+i;
        }
        System.out.println("output = "+sumNum);
        sc.close();
    }
}