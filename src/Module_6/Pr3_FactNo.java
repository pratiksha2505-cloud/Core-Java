package Module_6;

import java.util.Scanner;

public class Pr3_FactNo {

	public int factorial(int num)
	{
		int fact=1;
		if(num==1)
			return 1;
		else
			fact=factorial(num-1)*num;
		return fact;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter No : ");
		Scanner sc=new Scanner(System.in);
		int no=sc.nextInt();
		Pr3_FactNo f=new Pr3_FactNo();
		System.out.println("Factorial of no :"+f.factorial(no));
		sc.close();
	}

}
