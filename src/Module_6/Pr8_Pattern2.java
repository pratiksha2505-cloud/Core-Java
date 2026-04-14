/*
 * Pattern 2
 * 2) 
1 
01 
101 
01010 
101010
 */
package Module_6;

import java.util.Scanner;

public class Pr8_Pattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num,i,j,rem;
		System.out.println("Enter No :");
		Scanner sc=new Scanner(System.in);
		
		num=sc.nextInt();
		
		for(i=1;i<=num;i++)
		{
			for(j=i;j>0;j--)
			{
				rem=j%2;
					System.out.print(rem + " ");
				
			}
			System.out.println();
		}
		sc.close();
	}

}
