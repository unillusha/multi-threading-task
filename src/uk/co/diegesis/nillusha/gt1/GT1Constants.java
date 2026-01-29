package uk.co.diegesis.nillusha.gt1;

public class GT1Constants {
	public static final int THREAD_SLEEP_TIME = 1000;
	public static final int MANAGER_SLEEP_TIME = 10000;
	public static final int NUMBER_OF_THREADS = 3;
	
	// Thread messages
    public static final String THREAD_START_MSG = "Thread %d started";
    public static final String THREAD_RUNNING_MSG = "Thread %d is running";
    public static final String THREAD_INTERRUPTED_MSG = "Thread %d interrupted!";
    public static final String THREAD_EXIT_TRUE_MSG = "isExiting = true";
    public static final String THREAD_EXIT_MSG = "Thread %d exiting";

    // Manager messages
    public static final String MANAGER_START_MSG = "Manager: Starting one thread...";
    public static final String MANAGER_START_MANY_MSG = "Manager: Starting %d threads...";
    public static final String MANAGER_START_DATA_MSG = "Manager: Starting data threads...";
    public static final String ALL_THREADS_STOPPED_MSG = "Manager: All threads stopped.";
    public static final String THREAD_STARTED_MSG = "Manager: Thread %d starting.";
    public static final String MANAGER_WAKE_MSG = "Manager: Waking up.";
    public static final String THREAD_EXIT_SIGNAL_MSG = "Manager: Sent exit signal to thread %d.";
    public static final String THREAD_CONFIRMED_EXIT_MSG = "Manager: Thread %d confirmed exited.";
    public static final String MANAGER_STOP_MSG = "Manager: End runOneThread";
    public static final String THREAD_ALIVE_MSG = "Manager: Thread %d is alive.";
    
    // Synchronised data message
    public static final String THREAD_INCREMENT_MSG = "Protected value incremented to %d";
    public static final String THREAD_DECREMENT_MSG = "Protected value decremented to %d";
    public static final String THREAD_FINAL_VALUE_MSG = "Final value: ";

}
