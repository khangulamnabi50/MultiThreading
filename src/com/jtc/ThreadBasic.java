package com.jtc;

/*
public class ThreadBasic {
public static void main(String[] args) {
	System.out.println("Hello World ");
	System.out.println("Thread Name :- "+ Thread.currentThread().getName());
}
}

//Hello World 
//Thread Name :- main
*/

//CREATE THREAD  1 -> extends thread class   


//Step 1: extend the thread class

/*
class MyThread extends Thread{
	 // Step 2: override run method and define thread work in it  
	public void run() {
		System.out.println("Hello World "  + Thread.currentThread().getName());
		System.out.println("Thread Learning "  + Thread.currentThread().getName());
	}
}


class ThreadBasic{
	public static void main(String[] args) {
		// Step 4: Thread object make
		MyThread t1 = new MyThread();
	
		t1.start(); // create new thread via JVM and internally call the run method
		
		// main thread
		System.out.println(" Main thread: " + Thread.currentThread().getName());
		
	}
}
*/
/*
O/P ->
Main thread: main
Hello World Thread-0
Thread Learning Thread-0

*/

/*
class MyThread extends Thread {
    public void run() {
        System.out.println("Running in thread: " + Thread.currentThread().getName());
    }
}

public class ThreadBasic {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();

        t1.run();  // ❌ Runs in main thread

        t1.start(); // ✅ Creates new thread
    }
}
*/
//Running in thread: main     // from run()
//Running in thread: Thread-0 // from start()


//2 create thread implementing runnable interface

/*
class MyThread implements Runnable{
	
	public void run() {                  // Running state
		System.out.println("thread task : " + Thread.currentThread().getName());
	}
}

class ThreadBasic{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();   // New state
		Thread task = new Thread(t1);
		task.start();                  // Runnable state
		// main thread
				System.out.println(" Main thread: " + Thread.currentThread().getName());	
	}
}

*/

/*
 * getState() -> Returns the state of this thread
 * public enum State -> { NEW, RUNNABLE, BLOCKED ,WAITITNG, TERMINATED }
                           
 */

/*
Que: Thread.sleep() kis thread ko sleep karta hai?
Ans: Jis thread mein sleep() likha hota hai, wahi thread so jaata hai. 
   Yahan t1 thread sleep karta hai, not main thread.
 
 main Thread state => Thread.currentThread().getName()
 */

/*
class ThreadBasic extends Thread{
	public void run() {
		System.out.println("RUNNING");
		try{
		  Thread.sleep(2000);	  // t1 thread h
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}

	public static void main(String[] args) throws InterruptedException {
		ThreadBasic t1 = new ThreadBasic();
		System.out.println(t1.getState()); // NEW  & show t1 thread state
		t1.start(); 
		System.out.println(t1.getState()); //   & show t1 thread state
		Thread.sleep(1000);  // mainmethod thread ko pause kr rhe h
		System.out.println(t1.getState());// t1 thread ki state => TIMED_WAITING  & show t1 thread state
	    t1.join();
// es statement ko jo method chala rha h ynha main method h wo wait krega 
//jab tak t1 thread execute na ho jaye tab tak main method apna kam nhi krega 
System.out.println(t1.getState());//TERMINATED //ye line tab hi exceute hogi jab t1.join() execute hoga 
	 
	}
}
*/

/*
 * | Time      | Thread     | Action                                                                          | State of `t1`                                             |
| --------- | ---------- | ------------------------------------------------------------------------------- | --------------------------------------------------------- |
| `t=0s`    | main       | `Main t1 = new Main();` → thread object ban gaya                                | `NEW`                                                     |
|           | main       | `System.out.println(t1.getState());`                                            | Prints: `NEW`                                             |
|           | main       | `t1.start();` → JVM new thread banata hai (child thread `t1`)                   | Now `RUNNABLE`                                            |
|           | `t1`       | `run()` method call hota hai → prints: `RUNNING`                                | `RUNNING`                                                 |
| `t~0.01s` | `t1`       | `Thread.sleep(20000)` → t1 thread goes into `TIMED_WAITING` (20 sec ke liye)    | `TIMED_WAITING`                                           |
|           | main       | `System.out.println(t1.getState());`                                            | Prints: `RUNNABLE` or `TIMED_WAITING` (depends on timing) |
|           | main       | `Thread.sleep(10000);` → main thread ab 10 sec ke liye so jaata hai             | `main → SLEEPING`                                         |
| `t=10s`   | main wakes | `System.out.println(t1.getState());` → ab t1 abhi bhi so raha h (10s remaining) | Prints: `TIMED_WAITING`                                   |
| `t=20s`   | `t1` wakes | `sleep(20000)` complete hota hai → run() finish → thread ends                   | `TERMINATED`                                              |

 */

/*
class ThreadBasic extends Thread{

public void run() {
	for(int i = 0; i<=5; i++) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
		       System.out.println(e);
		}
		System.out.println(i);
	}
}

public static void main(String[] args) {
	ThreadBasic h1 = new ThreadBasic();
	h1.start();
}
}

*/

/*
class ThreadBasic extends Thread{
	public void run() {
		try {
		Thread.sleep(5000);
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		ThreadBasic t1 = new ThreadBasic();
		t1.start();
		t1.join(); 
// t1 jb tak apna work complete nhi kr leta tab tak main method nhi chalega
// main method 5 second tak wait krta ki t1 apna work complete kr le		
		System.out.println("Hello");
	}
}

*/











