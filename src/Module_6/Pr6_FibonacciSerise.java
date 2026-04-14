/*
 * W.A.J.P for create Fibonacci Series. 
 */
package Module_6;

import java.util.Scanner;

public class Pr6_FibonacciSerise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num,i,a,b,c;
		a=1;
		b=2;
		Scanner scn=new Scanner(System.in);
		System.out.println("Print Fibonacci serise upto Number :");
		num=scn.nextInt();
		System.out.print(a +" "+b+" ");
		for(i=3;i<=num;i++)
		{
			c=a+b;
			System.out.print(c+" ");
			a=b;
			b=c;
		}
		scn.close();
	}

}
