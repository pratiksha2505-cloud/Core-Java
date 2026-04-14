//WAP to create one thread by implementing Runnable interface in 
//Class. 

package Module_6;


public class Pr20_RunnableInterfaceThreadEx {

	//class implementing runnable interface
	static class MyTask implements Runnable
	{
		private String taskName;
		
		//Constructor set to taskname
		public MyTask(String taskName) {
			if(taskName==null || taskName.trim().isEmpty())
				throw new IllegalArgumentException();
			this.taskName = taskName;
		}
		
		// The run() method contains the code executed by the thread
		@Override
		public void run() {
			// TODO Auto-generated method stub
			try
			{
				for(int i=1;i<=5;i++)
				{
					System.out.println(taskName+"-Count : "+i);
					Thread.sleep(500);
				}
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				System.out.println(taskName+" was intrupted.");
				Thread.currentThread().interrupt();
			}
		}

		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			//Create runnable object
			MyTask task=new MyTask("Task 1");
			
			//Pass this runnable object to thread object
			Thread t1=new Thread(task);
			
			//start the thread
			t1.start();
			t1.join();
			
			// Main thread work
            for (int i = 1; i <= 5; i++) 
            {
                System.out.println("Main Thread - Count: " + i);
                Thread.sleep(700); // Pause for 0.7 seconds
            }
            
         // Wait for the worker thread to finish
            t1.join();
            System.out.println("Both threads have finished execution.");
			
		}
		catch(InterruptedException e)
		{
			System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt();
		}
		catch (IllegalArgumentException e) {
			// TODO: handle exception
			System.out.println("Unexpected Error : "+e.getLocalizedMessage());
		}
	}

}
