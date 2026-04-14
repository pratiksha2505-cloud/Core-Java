//WAP to update specific array element by given element.
package Module_6;

import java.util.Scanner;

public class Pr23_UpdateElement_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Array Size : ");
		Scanner sc=new Scanner(System.in);
		
		int size=sc.nextInt();
		System.out.println("Enter elements of an array :");
		sc.nextLine();
		String fruits[]=new String[size];
		for(int i=0;i<size;i++)
		{
			fruits[i]=sc.nextLine();
		}
		System.out.println();
		//Print array element
		for(String fruit:fruits)
			System.out.print(fruit+"  ");
		System.out.println("\n Type name of element which you want to update : ");
		String f=sc.nextLine();
		System.out.println(" Updated fruit Name :");
		String s=sc.nextLine();
		
		for(int i=0;i<size;i++)
		{
			if(fruits[i].toString().equals(f))
			{
				//System.out.println("hi");
				fruits[i]=s;
				break;
			}
			
		}
		System.out.println();
		for(String fruit:fruits)
			System.out.print(fruit+"  ");
		sc.close();
	}

}
