import java.util.Scanner;

public class tablePrint {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        
    // Enter input 
    System.out.println("Enter your Number");
    int num = sr.nextInt();

    // for loop
    for(int i =1 ; i<=10; i++){
        System.out.println( num +"X" + i + "="+(num * i));
    }
 sr.close();
    }
}
