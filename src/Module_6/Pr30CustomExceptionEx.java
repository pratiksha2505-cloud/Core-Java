/*
 * W.A.J.P. to create a custom exception if Customer withdraw amount 
which is greater than account balance then program will show custom 
exception otherwise amount will deduct from account balance. 
Account balance is:2000 Enter withdraw 
amount:2500 
Sorry, insufficient balance, you need more 500 Rs.To perform 
this transaction.
 */
package Module_6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Pr30CustomExceptionEx {
	private static final Exception Exception = null;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double withdraw_amt=0,balance,amt;
		String AccNo="SBI10091";
		balance=2000.00;
		try
		{
			
			System.out.println("Enter Withdraw Amount : ");
			withdraw_amt=sc.nextDouble();
			sc.nextLine();
			if(withdraw_amt>balance)
			{
				throw Exception;	
			}
			else
			{
				System.out.println("Old Balance : "+ balance);
				balance=balance-withdraw_amt;
				System.out.println("Withdraw Amount : "+withdraw_amt);
				System.out.println("New Balance : "+balance);
			}
			
		}
		catch(InputMismatchException e)
		{
			System.out.println("Input data error.Please enter numbers only.");
		}
		catch(Exception e)
		{	
			amt=withdraw_amt-balance;
			System.out.println("Sorry, insufficient balance, you need more"+amt+" Rs.To perform this transaction.");
		}
		finally
		{
			sc.close();
		}
	}

}
