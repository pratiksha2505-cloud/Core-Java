//WAP to demonstrate try catch block. 
package Module_6;
import java.util.*;
public class Pr18_tryCatchDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try
		{
			// Prompt user for input
            System.out.print("Enter an integer: ");
            int number = sc.nextInt();

            // Example: Division operation
            System.out.print("Enter a divisor: ");
            int divisor = sc.nextInt();

            // This may throw ArithmeticException if divisor is zero
            int result = number / divisor;
            
            System.out.println("Result : "+result);
		}
		catch(InputMismatchException e)
		{
			System.out.println("Error: Please enter valid integers only.");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Error : Number can't be divide by 0.");
		}
		catch(Exception e)
		{
			System.out.println("Unexpected Error occured : "+e.getMessage());
		}
		finally
		{
			System.out.println("Program Execution Completed.");
			sc.close();
		}
	}

}
