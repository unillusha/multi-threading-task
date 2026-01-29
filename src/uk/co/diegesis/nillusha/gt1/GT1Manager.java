package uk.co.diegesis.nillusha.gt1;

import java.lang.Thread;

public class GT1Manager {
	
	public void runOneThread() {
		System.out.println(GT1Constants.MANAGER_START_MSG);
		
		// Instance of GT1Thread
		GT1Thread gt1Thread = new GT1Thread();
		
		// start it
		gt1Thread.start();
		System.out.printf(GT1Constants.THREAD_STARTED_MSG + "%n", gt1Thread.threadId());
		
		
		
		// sleep the main thread
		try {
			Thread.sleep(GT1Constants.MANAGER_SLEEP_TIME);
			System.out.println(GT1Constants.MANAGER_WAKE_MSG);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Exit
		gt1Thread.setExit();
		System.out.printf(GT1Constants.THREAD_EXIT_SIGNAL_MSG + "%n", gt1Thread.threadId());
		
		// Wait until all threads complete
		try {
			 // Continuously check if the current thread is still alive
			while (gt1Thread.isAlive()) {
				System.out.printf(GT1Constants.THREAD_ALIVE_MSG + "%n", gt1Thread.threadId());
				// Use join with timeout to avoid blocking indefinitely
				gt1Thread.join(100);
				
			}

			System.out.printf(GT1Constants.THREAD_CONFIRMED_EXIT_MSG + "%n", gt1Thread.threadId());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(GT1Constants.MANAGER_STOP_MSG);
		System.out.println("");
		return;
				
	}
	
	public void runManyThreads() {
		System.out.printf(GT1Constants.MANAGER_START_MANY_MSG + "%n", GT1Constants.NUMBER_OF_THREADS);
		
		// Create & initialise an array of the above thread objects.
		GT1Thread[] gt1ThreadArray = new GT1Thread[GT1Constants.NUMBER_OF_THREADS];
		for (int i = 0; i < gt1ThreadArray.length; i++) {
			gt1ThreadArray[i] = new GT1Thread(); // Create a new GT1Thread instance and store it in the array
			gt1ThreadArray[i].start(); 		   	 // Start all threads first
		    System.out.printf(GT1Constants.THREAD_STARTED_MSG + "%n", gt1ThreadArray[i].threadId());
		    
		}
		
		// Let thread run
		try {
			Thread.sleep(GT1Constants.MANAGER_SLEEP_TIME);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Signal all threads to exit
		for (GT1Thread iThread : gt1ThreadArray) {
			iThread.setExit();
			System.out.printf(GT1Constants.THREAD_EXIT_SIGNAL_MSG + "%n", iThread.threadId());

		}
		
		// Wait for all threads to complete
	    for (GT1Thread iThread : gt1ThreadArray) {
	        try {
	        	while (iThread.isAlive()) {	
	        		iThread.join(100);
					
				}
	            System.out.printf(GT1Constants.THREAD_CONFIRMED_EXIT_MSG + "%n", iThread.threadId());
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }

	    System.out.println(GT1Constants.ALL_THREADS_STOPPED_MSG);
		System.out.println("");
	    return;

	}
	
	public void runThreadsData() {
		// Create sync data
		GT1SynchronisedData sharedData = new GT1SynchronisedData();
		System.out.println(GT1Constants.MANAGER_START_DATA_MSG);
		
		//Create & start threads
		GT1Thread[] gt1ThreadArray = new GT1Thread[GT1Constants.NUMBER_OF_THREADS];
		for (int i = 0; i < gt1ThreadArray.length; i++) {
			gt1ThreadArray[i] = new GT1Thread(sharedData);
			gt1ThreadArray[i].start();
		    System.out.printf(GT1Constants.THREAD_STARTED_MSG + "%n", gt1ThreadArray[i].threadId());
		    
		}
		
		// Let thread run
		try {
			Thread.sleep(GT1Constants.MANAGER_SLEEP_TIME);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Signal all threads to exit
		for (GT1Thread gt1Thread : gt1ThreadArray) {
			gt1Thread.setExit();
			System.out.printf(GT1Constants.THREAD_EXIT_SIGNAL_MSG + "%n", gt1Thread.threadId());

		}
		
		// Wait for all threads to complete
	    for (GT1Thread gt1Thread : gt1ThreadArray) {
	        try {
	        	while (gt1Thread.isAlive()) {	// Checking is thread is live
	        		gt1Thread.join(100); 		// Prevent indefinite blocking
					
				}
	            System.out.printf(GT1Constants.THREAD_CONFIRMED_EXIT_MSG + "%n", gt1Thread.threadId());
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
	    
	    System.out.println(GT1Constants.THREAD_FINAL_VALUE_MSG + sharedData.getValue());
		
		return;
	}
	

}
