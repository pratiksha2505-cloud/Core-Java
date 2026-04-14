/*
 * W.A.J.P to check given number is Armstrong or not? 
 */
package Module_6;

import java.util.Scanner;

public class Pr5ArmstrongNO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num,num1,rem,sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number :");
		num=sc.nextInt();
		num1=num;
		int digit=String.valueOf(num).length();
		
		while(num !=0)
		{
			rem=num%10;
			sum +=Math.pow(rem, digit);
			num=num/10;
		}
		
		if(num1==sum)
		{
			System.out.println(num1 +" is an armstrong number.");
		}
		else
		{
			System.out.println(num1 +" is not an armstrong number.");
		}
		sc.close();
	}

}
