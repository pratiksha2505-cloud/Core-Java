package Module_6;

import java.util.Scanner;

//WAP to Compare Two String. 
public class Pr16StringCompare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter two string for comparison");
		System.out.println("Enter String 1:");
		Scanner sc =new Scanner(System.in);
		String s1,s2;
		s1=sc.nextLine();
		System.out.println("Enter String 2 :");
		s2=sc.nextLine();
		if(s1.compareTo(s2)>0)
			System.out.println("String 1 is bigger than String 2");
		else if(s1.compareTo(s2)<0)
			System.out.println("String 1 is smaller than String 2");
		else
			System.out.println("Both Strings are equal");
		sc.close();
			
	}

}
