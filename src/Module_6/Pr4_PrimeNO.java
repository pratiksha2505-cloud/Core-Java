/*
 * W.A.J.P to check given number is Prime or not? 
 */
package Module_6;

import java.util.Scanner;

public class Pr4_PrimeNO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Number : ");
		int i,no,count=0;
		Scanner scn=new Scanner(System.in);
		no=scn.nextInt();
		
		for (i=1;i<=no;i++)
		{
			if(no%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println(no + "  is a prime number.");
		}
		else 
		{
			System.out.println(no + " is not a prine number.");
		}
		scn.close();
	}

}
