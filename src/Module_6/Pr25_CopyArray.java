//WAP to Copy one array into another 
package Module_6;

import java.util.Scanner;

public class Pr25_CopyArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int size;
		System.out.println("Enter Size of Int Array A: ");
		Scanner sc=new Scanner(System.in);
		size=sc.nextInt();
		sc.nextLine();
		int a[]=new int[size];
		int b[]=new int[size];
		System.out.println("Enter "+size+"int numbers");
		for(int i=0;i<size;i++)
		{
			a[i]=sc.nextInt();
			b[i]=a[i];
		}
		System.out.println("Array A");
		for(int i=0;i<size;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println("\nArray B");
		for(int i=0;i<size;i++)
		{
			System.out.print(b[i]+" ");
		}
		sc.close();
	}

}
