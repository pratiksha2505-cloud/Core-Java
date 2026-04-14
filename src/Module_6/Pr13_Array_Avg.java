//WAP to calculate the average value of array elements.
package Module_6;

import java.util.Scanner;

public class Pr13_Array_Avg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Array Size : ");
		Scanner sc=new Scanner(System.in);
		int size =sc.nextInt();
		int sum=0;
		double avg=0;
		sc.nextLine();
		int a[]=new int[size];
		System.out.println("Enter int values of array : ");
		for(int i=0;i<size;i++)
		{
			a[i]=sc.nextInt();
			sum+=a[i];
		}
		System.out.println("Sum : "+sum);
		avg=sum/size;
		System.out.println("Average : "+avg);
		sc.close();
	}

}
