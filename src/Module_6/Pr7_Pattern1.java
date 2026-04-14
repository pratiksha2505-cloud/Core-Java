/*
 * W.A.J.P to Print pattern Given Below. 
1) 
1 
12 
123 
1234 
12345
 */
package Module_6;

import java.util.Scanner;

public class Pr7_Pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter No to print number triangle : ");
		int num,i;
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		for( i=1;i<=num;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		sc.close();
	}

}
