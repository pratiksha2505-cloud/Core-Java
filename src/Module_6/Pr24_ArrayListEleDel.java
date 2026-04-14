//WAP to remove the third element from a array list. 
package Module_6;

import java.util.*;


public class Pr24_ArrayListEleDel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Arraylist size : ");
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		sc.nextLine();
		List<String> fruits =new ArrayList<>();
		System.out.println("Enter Fruits name :");
		//get arraylist element
		for(int i=0;i<size;i++)
		{
			
			fruits.add(sc.nextLine());
		}
		System.out.println("Fruit List :");
		for(String fruit:fruits)
		{
			System.out.print(fruit+" ");
		}
		fruits.remove(2);
		System.out.println("\n Fruit list after removal of 3rd element :");
		for(String fruit:fruits)
		{
			System.out.print(fruit+" ");
		}
		
		sc.close();
	}

}
