/*
 * W.A.J.P. Create an abstract class 'Parent' with a method 'message'. It 
has two subclasses each having a method with the same name 
'message' that prints "This is first subclass" and "This is second 
subclass" respectively. 
Call the methods 'message' by creating an object for each subclass.
 */
package Module_6;

abstract class Parent
{
	abstract void message();
}
class FirstChild extends Parent
{

	@Override
	void message() {
		// TODO Auto-generated method stub
		System.out.println("This is First Subclass.");
	}
	
}
class SecondChild extends Parent
{

	@Override
	void message() {
		// TODO Auto-generated method stub
		System.out.println("This is Second Subclass.");
	}
	
}
public class Pr28AbstractEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstChild f1=new FirstChild();
		f1.message();
		SecondChild s1=new SecondChild();
		s1.message();
	}

}
