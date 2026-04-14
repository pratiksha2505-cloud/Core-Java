//WAP to concatenate a given string to the end of another string. 
package Module_6;

import java.util.Scanner;

public class Pr17_String_Append {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter String 1 : ");
		Scanner sc=new Scanner(System.in);
		StringBuffer s1=new StringBuffer(sc.nextLine());
		
		System.out.println("Enter String 1 : ");
		StringBuffer s2=new StringBuffer(sc.nextLine());
		
		System.out.println("Append 2nd string to 1st :");
		System.out.println(s1.append(s2));
		sc.close();
	}

}
