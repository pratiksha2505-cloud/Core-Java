/*
 *   * 
*  * * * 
* * * * * * 
*  * * * 
*    *
 */
package Module_6;

import java.util.Scanner;

public class Pr10_Pattern_star_diamond {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num,i,j,k;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter No : ");
		num=sc.nextInt();
		
		for(i=1;i<=num;i++)
		{
			for(j=num-i;j>0;j--)
			{
				System.out.print(" ");
				
			}
			for(k=1;k<=i;k++)
			{
				if(i%2!=0)
				{
					System.out.print("* ");
				}
				
			}
			System.out.println();
		}
		for(i=num-1;i>0;i--)
		{
			for(j=num-i;j>0;j--)
			{
				System.out.print(" ");
				
			}
			for(k=1;k<=i;k++)
			{
				if(i%2!=0)
				{
					System.out.print("* ");
				}
				
			}
			System.out.println();
		}
		sc.close();
	}

}
