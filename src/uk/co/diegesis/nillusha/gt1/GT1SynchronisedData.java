package uk.co.diegesis.nillusha.gt1;


public class GT1SynchronisedData {
	
	private long myprotectedInt = 0;
	
	public synchronized void incrementMyValue() {
		myprotectedInt++;
		System.out.printf(GT1Constants.THREAD_INCREMENT_MSG + "%n", myprotectedInt);
		return;
	}
	
	public synchronized void decrementMyValue() {
		myprotectedInt--;
		System.out.printf(GT1Constants.THREAD_DECREMENT_MSG + "%n", myprotectedInt);
		return;
	}
	
	public synchronized long getValue() { 
		return myprotectedInt; 
	}

}
