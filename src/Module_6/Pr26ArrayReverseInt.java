//WAP to reverse an array of integer values. 
package Module_6;

import java.util.Scanner;

public class Pr26ArrayReverseInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Array Size :");
		Scanner sc=new Scanner(System.in);
		int size;
		int i,j;
		size=sc.nextInt();
		int a[]=new int[size];
		int b[]=new int[size];
		sc.nextLine();
		System.out.println("Enter "+size+"no of element for Array:");
		for( i=0;i<size;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Array A:");
		for( i=0;i<size;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println("\nPrint Reverse of Array A:");
		j=0;
		for( i=size-1;i>=0;i--)
		{
			
			b[j]=a[i];
			System.out.print(b[j]+" ");
			j++;
		}
		sc.close();
	}

}
