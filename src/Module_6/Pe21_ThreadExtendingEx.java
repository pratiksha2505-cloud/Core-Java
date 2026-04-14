//WAP to create one thread by extending Thread class in another 
//Class.
package Module_6;

class MyThread extends Thread
{
	private String message;

	public MyThread(String message) {
		if(message==null || String.valueOf(message).isEmpty())
		{
			this.message="Default Message";
		}
		this.message = message;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		//super.run();
		
		try
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println(Thread.currentThread().getName()+"-"+i);
				Thread.sleep(500);
			}
		}
		catch(InterruptedException e)
		{
			System.out.println(Thread.currentThread().getName()+" was intrupted");
		}
		
	}
	
	
}
public class Pe21_ThreadExtendingEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyThread mT=new MyThread("My Task");
		mT.start();
		
	
		try
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println(Thread.currentThread().getName()+"-Main Thread Working - "+i);
				Thread.sleep(700);
			}
		}
		catch(InterruptedException e)
		{
			System.out.println("Main Thread was intrupted");
		}
	}

}
