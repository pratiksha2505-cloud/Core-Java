//WAP to find the index of an array element.
package Module_6;

import java.util.Scanner;

public class Pr14_IndexArrayFind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter size of array");
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		//For string array we should have to write below line before entering data from user
		//sc.nextLine();
		sc.nextLine();
		String s;
		String fruit[]=new String[size];
		System.out.println("Enter Fruits name :");
		for(int i=0;i<size;i++)
		{
			fruit[i]=sc.nextLine();
		}
		//Print Elements
		for(int i=0;i<size;i++)
		{
			System.out.print(fruit[i]+" ");
		}
		System.out.println();
		System.out.println("Enter name of fruit to find INDEX :");
		s=sc.nextLine();
		System.out.println(s);
		int index=-1;
		
		for(int i=0;i<size;i++)
		{
			if(s.equals(fruit[i]))
			{
				index=i;
				break;
			}
		}
		
			System.out.println("Index of "+s+": "+index);
				
			sc.close();
	}

}
