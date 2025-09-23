import java.util.Scanner;
class simple interest
{

public class SimpleInterestCalculator 
    public static void main(String[] args)
 {
        
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the principal amount: ");
        double principal = scanner.nextDouble();

 
        System.out.print("Enter the annual interest rate (in percentage): ");
        double rate = scanner.nextDouble();

        
        System.out.print("Enter the time period in years: ");
        double time = scanner.nextDouble();

       
        double simpleInterest = (principal * rate * time) / 100;

      
        System.out.println("Simple Interest: " + simpleInterest);

        
        scanner.close();
    }
}
