//WAP to iterate through all elements in an array list.
package Module_6;
import java.util.*;
public class Pr22_ArraylistIteration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Create Arraylist
		List<String> fruits=new ArrayList<>();
		
		//Initialise values to arrayList
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Kiwi");
		fruits.add("Papaya");
		
		//check if list is empty before start iteration
		if(fruits.isEmpty())
		{
			System.out.println("Arraylist is empty.There is nothing to start Iteration.");
			return ;
		}
		
		//Iteration using for each loop
		System.out.println("Iteration using for each loop");
		for(String fruit:fruits)
		{
			System.out.println(fruit);
		}
		
		//Iteration using for loop
		System.out.println("Iteration using for loop");
		for(int i=0;i<fruits.size();i++)
		{
			System.out.println("Index "+i+" : "+fruits.get(i));
		}
		
		//Itration using Iterator 
		System.out.println("Iteration using iterator");
		Iterator<String> iterator=fruits.iterator(); 
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
		}
		//Iteration using foreach method
		System.out.println("Iteration Using foreach() Method");
		fruits.forEach(System.out::println);
			
		
	}

}
