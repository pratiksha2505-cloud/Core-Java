/*
 * W.A.J.P. which will ask the user to enter his/her marks (out of 100). 
Define a method that will display grades according to the marks 
entered as below: 
Marks    Grade 
91-100   AA
81-90    AB 
71-80    BB
61-70    BC
51-60    CD
41-50    DD
<=40     Fail
*/
package Module_6;

import java.util.Scanner;

public class Pr29MarkGradeEx {

	public String FindGrade(int mark)
	{
		String grade=null;
		if(mark>=91 && mark<=100 )
			grade="AA";
		else if(mark>=81 && mark<=90)
			grade="AB";
		else if(mark>=71 && mark<=80)
			grade="BB";
		else if(mark>=61 && mark<=70)
			grade="BC";
		else if(mark>=51 && mark<=60)
			grade="CD";
		else if(mark>=41 && mark<=50)
			grade="DD";
		else if(mark<=40)
			grade="Fail";
			
		return grade;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Marks (Between 0-100) : ");
		int marks;
		String grade;
		Pr29MarkGradeEx m=new Pr29MarkGradeEx();
		Scanner sc=new Scanner(System.in);
		try
		{
			
			marks=sc.nextInt();
			sc.nextLine();
			if(marks <0 || marks>100)
			{
				System.out.println("Please Enter marks between 0 to 100.");
				return;
			}
			else
			{
				grade=m.FindGrade(marks);
				System.out.println("Grade : "+ grade);
			}
		}
		catch(Exception e)
		{
			System.out.println("\nInvalid input. Please enter integer input");
		}
		finally {
			sc.close();
		}
	}

}
