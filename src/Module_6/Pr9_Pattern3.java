/*
 * 1 
  2 2 
 3 3 3 
4 4 4 4
 */
package Module_6;

import java.util.Scanner;

public class Pr9_Pattern3 {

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
				System.out.print(i+" ");
			}
			System.out.println();
		}
		sc.close();
	}

}
