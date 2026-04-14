/*
 * W.A.J.P to Take three numbers from the user and print the greatest 
number. 
 */
package Module_6;

import java.util.Scanner;

public class Pr1_max_3num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,c,max;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter No 1 :");
		a=sc.nextInt();
		System.out.println("Enter No 2 :");
		b=sc.nextInt();
		System.out.println("Enter No 3 :");
		c=sc.nextInt();
		
		if(a>=b && a>=c)
			max=a;
		else if(b>=a && b>=c)
			max=b;
		else
			max=c;
		System.out.println("Maximum No : "+max);
		sc.close();	
	}

}
