//WAP to find the maximum and minimum value of an array.
package Module_6;

import java.util.Scanner;

public class Pr15_MaxMinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Array Size : ");
		Scanner sc=new Scanner(System.in);
		int size =sc.nextInt();
		int max=0,min;
		
		sc.nextLine();
		int a[]=new int[size];
		System.out.println("Enter int values of array : ");
		for(int i=0;i<size;i++)
		{
			a[i]=sc.nextInt();
		}
		min=a[0];
		for(int i=0;i<size;i++)
		{
			System.out.print(a[i]+" ");
			if(max<a[i])
				max=a[i];
			if(min>a[i])
				min=a[i];
		}
		System.out.println();
		System.out.println("Maximum No : "+max );
		System.out.println("Minimum No : "+min);
		sc.close();
	}

}
