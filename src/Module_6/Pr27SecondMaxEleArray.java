//WAP to find the second largest element in an array.
package Module_6;

import java.util.Scanner;

public class Pr27SecondMaxEleArray {
public static Integer  secondLargestNum(int[] a)
{
	if(a==null || a.length<2)
	{
		return null;
	}
	Integer large=null;
	Integer secondlarge=null;
	
	for(int no:a)
	{
		if(large==null || no>large)
		{
			secondlarge=large;
			large=no;
		}
		else if(no!=large && (secondlarge == null || no>secondlarge))
		{
			secondlarge=no;
		}
	}
	return secondlarge;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		try
		{
			int size;
			System.out.println("Enter Array Size : ");
			size=sc.nextInt();
			
			if(size<0)
			{
				System.out.println("Array size must be positive.");
				return;
			}
			int a[]=new int[size];
			System.out.println("Enter "+size+" integer elements :");
			for(int i=0;i<size;i++)
			{
				a[i]=sc.nextInt();
			}
			sc.nextLine();
			for(int no:a)
			{
				System.out.print(no+" ");
			}
			Integer secondLarge=secondLargestNum(a);
			
			if(secondLarge==(Integer)null)
			{
				System.out.println("\nNo second largest element found (array may have all equal elements or too few elements).");
			}
			else
			{
				System.out.println("\nSecond largest element is : "+ secondLarge);
			}
		}
		catch(Exception e)
		{
			//System.out.println("Invalid Input. Please enter integers value only.");
			System.out.println("\n"+e.getLocalizedMessage());
			System.out.println(e);
		}
		finally {
			sc.close();
		}
	}

}
