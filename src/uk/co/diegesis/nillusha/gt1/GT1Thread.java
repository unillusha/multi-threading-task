package uk.co.diegesis.nillusha.gt1;
import java.lang.Thread;
import java.util.concurrent.ThreadLocalRandom;

public class GT1Thread extends Thread {
	
	boolean isExiting = false;
	private GT1SynchronisedData sharedData = new GT1SynchronisedData();
	private final boolean isDataThread;
	
	// Constructor for no sharedData
	public GT1Thread() {
		// TODO Auto-generated constructor stub
		this.sharedData = null;
		this.isDataThread = false;
	}
	
	// Constructor for sharedData
	public GT1Thread(GT1SynchronisedData data) {
		// TODO Auto-generated constructor stub
		this.sharedData = data;
		this.isDataThread = true;
		
	}
	

	public void run() {
		System.out.printf(GT1Constants.THREAD_START_MSG + "%n", threadId());
		
		while (!isExiting) {
			try {
				// Check if this is a data-modifying thread and shared data is available
				if (sharedData != null && isDataThread) {
					// Randomly decide whether to increment or decrement the shared value
					if (ThreadLocalRandom.current().nextBoolean()){
						sharedData.incrementMyValue();	// Safely increment shared data
						
					} else {
						sharedData.decrementMyValue();	// Safely decrement shared data
					}
					
				}
				System.out.printf(GT1Constants.THREAD_RUNNING_MSG + "%n", threadId());
				Thread.sleep(GT1Constants.THREAD_SLEEP_TIME);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.printf(GT1Constants.THREAD_INTERRUPTED_MSG + "%n", threadId());
				e.printStackTrace();
			}
			
		}
		
		System.out.printf(GT1Constants.THREAD_EXIT_MSG + "%n", threadId());
		
		return;
		
	}
	
	public void setExit() {
		isExiting = true;
		System.out.println(GT1Constants.THREAD_EXIT_TRUE_MSG);
		
		return;
	}
	
	  
	  
}