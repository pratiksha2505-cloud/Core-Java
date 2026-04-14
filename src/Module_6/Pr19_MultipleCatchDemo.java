//WAP to demonstrate multiple catch blocks 
package Module_6;
import java.util.*;
public class Pr19_MultipleCatchDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try 
		{
			int num1,num2,res;
			System.out.println("Enter 1st Integer : ");
			num1=sc.nextInt();
			
			System.out.println("Enter 2nd Integer : ");
			num2=sc.nextInt();
			
			res=num1/num2;
			System.out.println("Result of Division : "+res);
			
			// Accessing an array index (may throw ArrayIndexOutOfBoundsException)
            int[] arr = {10, 20, 30};
            System.out.print("Enter array index to access (0-2): ");
            int index = sc.nextInt();
            System.out.println("Value at index " + index + ": " + arr[index]);
			
		}
		catch (InputMismatchException e) {
			// TODO: handle exception
			System.out.println("Error : Please enter integer numbers only.");
		}
		catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("Error : Number can't divide by 0.");
		}
		catch (ArrayIndexOutOfBoundsException e) {
			// TODO: handle exception
			System.out.println("Error : Invalid Array Index.");
		}
		catch(Exception e)
		{
			System.out.println("Unexpected Error : "+e.getLocalizedMessage());
		}
		finally
		{
			sc.close();
			System.out.println("Program Execution completed.");
		}
		
		
	}

}
