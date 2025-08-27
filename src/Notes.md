package com.jtc;

/*
public class Main {
public static void main(String[] args) {
	System.out.println("Hello World ");
	System.out.println("Thread Name :- "+ Thread.currentThread().getName());
}
}

Hello World 
Thread Name :- main
*/

// CREATE THREAD  1 -> extends thread class   

/*
  //Step 1: extend the thread class
 
class MyThread extends Thread{
	 // Step 2: override run method and define thread work in it  
	public void run() {
		System.out.println("Hello World "  + Thread.currentThread().getName());
		System.out.println("Thread Learning "  + Thread.currentThread().getName());
	}
}


class Main{
	public static void main(String[] args) {
		// Step 4: Thread object make
		MyThread t1 = new MyThread();
	
		t1.start(); // create new thread via JVM and internally call the run method
		
		// main thread
		System.out.println(" Main thread: " + Thread.currentThread().getName());
		
	}
}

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

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();

        t1.run();  // ❌ Runs in main thread

        t1.start(); // ✅ Creates new thread
    }
}

Running in thread: main     // from run()
Running in thread: Thread-0 // from start()

*/

// 2 create thread implementing runnable interface

/*
class MyThread implements Runnable{
	
	public void run() {                  // Running state
		System.out.println("thread task : " + Thread.currentThread().getName());
	}
}

class Main{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();   // New state
		Thread task = new Thread(t1);
		task.start();                  // Runnable state
		// main thread
				System.out.println(" Main thread: " + Thread.currentThread().getName());	
	}
}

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
class hello extends Thread{
	public void run() {
		System.out.println("RUNNING");
		try{
		  Thread.sleep(2000);	  // t1 thread h
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}

	public static void main(String[] args) throws InterruptedException {
		hello t1 = new hello();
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

*/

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

/*
class hello extends Thread{
	public void run() {
		try {
		Thread.sleep(5000);
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		hello t1 = new hello();
		t1.start();
		t1.join(); 
// t1 jb tak apna work complete nhi kr leta tab tak main method nhi chalega
// main method 5 second tak wait krta ki t1 apna work complete kr le		
		System.out.println("Hello");
	}
}

*/
//                               SetPriority

/*

class MyThread extends Thread{
	public void run() {
		System.out.println("Thread " + Thread.currentThread().getName() +
				            "  is Running with Priority " + Thread.currentThread().getPriority()  );
	}
}

class hello{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		MyThread t3 = new MyThread();
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.NORM_PRIORITY);
		t3.setPriority(Thread.MAX_PRIORITY);
		
		t1.setName("A");
		t2.setName("B");
		t3.setName("C");
		t1.start();
		t2.start();
		t3.start();
	}
}
*/

/*
class MyThread extends Thread{
	public void run() {
		for(int i=1; i<=5;i++) {
			System.out.println(Thread.currentThread().getName() +
		      "  is Running with Priority " + Thread.currentThread().getPriority() + "  count  " +i  );
		}
	}
}

class hello{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		MyThread t3 = new MyThread();
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.NORM_PRIORITY);
		t3.setPriority(Thread.MAX_PRIORITY);
		
		t1.setName("A");
		t2.setName("B");
		t3.setName("C");
		t1.start();
		t2.start();
		t3.start();
	}
}

*/

// konsa thread phle run krega jvm ke according

/*

class MyThread extends Thread {
    String name;

    MyThread(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("👷 " + name + " - Step " + i);
            try {
                Thread.sleep(3000); // delay to visualize switching
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class hello {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Ram");
        MyThread t2 = new MyThread("Ali");
        MyThread t3 = new MyThread("Shyam");

        t1.start();
        t2.start();
        t3.start();
    }
}

✅ JVM random decide karega ki pehle kaun chale — 
Ram bhi pehle chal sakta hai, Shyam bhi.

✅ Output order alag-alag baar run karne pe change ho sakta
hai, because JVM ke paas scheduler non-deterministic hai.

*/

// interrupt() method -> interrupt the thread when thread is sleep or wait

/*
  
class MyThread extends Thread{
	public void run() {
		try {
            System.out.println("😴 Sleeping for 5 seconds...");
			Thread.sleep(5000);
			System.out.println("⏰ Wake up normally!");
		} catch (InterruptedException e) {
		   System.out.println("⚠️ Interrupted while sleeping!"+e);
		}
		System.out.println("Thread is running");
	}
}

class hello{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		t1.start();
		t1.interrupt();
	}
}


 O/P
i)  when interrupt is not use
😴 Sleeping for 5 seconds...
⏰ Wake up normally!
Thread is running

ii) when interrupt is 

😴 Sleeping for 5 seconds...
⚠️ Interrupted while sleeping!java.lang.InterruptedException: sleep interrupted
Thread is running
*/

// yield() method -> current thread ko pause krke other thread ko chance den a execute krna 
//                   lekin ye guaranteed nhi h ki current thread pause ho and new thread execute ho   

/*
class MyThread extends Thread{
	public  MyThread(String name) {
		super(name);
	}
	public void run() {
		for(int i=1; i<=3;i++) {
			System.out.println(Thread.currentThread().getName() + "  is running" );
			Thread.yield();
		}
	}
}

class hello{
	public static void main(String[] args) {
		MyThread t1 = new MyThread("Thread t1");
		MyThread t2 = new MyThread("Thread t2");
		t1.start();
		t2.start();
		
	}
}

*/
/*
 * Thread t1  is running
Thread t1  is running
Thread t1  is running
Thread t2  is running
Thread t2  is running
Thread t2  is running

using yeild
Thread t2  is running
Thread t1  is running
Thread t2  is running
Thread t1  is running
Thread t2  is running
Thread t1  is running
 */

//    Demon Thread -> background thread

/*
 * Daemon thread = background helper.

JVM doesn't care about daemon threads when no user thread is left.

So even while(true) daemon thread dies when main thread dies.

That’s why "User Thread is running" prints only briefly.
 */


/*
class MyThread extends Thread{
	public void run() {
		while(true) {
			System.out.println("User Thread is running");
		}
		
	}
}

class hello{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		t1.start();
		System.out.println("main thread is finished");
	}
}
// O/P -> infinte times run 
*/

/*
class MyThread extends Thread{
	public void run() {
		while(true) {
			System.out.println("User Thread is running");
		}
		
	}
}

class hello{
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		t1.setDaemon(true);
		t1.start();
		System.out.println("main thread is finished");
	}
}
*/
// o/p -> output vary kr skta h depend on thread shedular

/*
 * main thread is finished
User Thread is running
User Thread is running
User Thread is running  
 */

/*

class DaemonExample extends Thread {
    public void run() {
        while (true) {
            System.out.println("🔧 Daemon thread running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("❌ Interrupted");
            }
        }
    }
}

public class hello {
    public static void main(String[] args) {
        DaemonExample t1 = new DaemonExample();     // Step 1
        t1.setDaemon(true);                         // Step 2
        t1.start();                                 // Step 3

        System.out.println("🏃 Main thread running..."); // Step 4
        try {
            Thread.sleep(3000);                     // Step 5
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println("🛑 Main thread finished!");  // Step 6
    }
}

/*
 * 🏃 Main thread running...
🔧 Daemon thread running...
🔧 Daemon thread running...
🔧 Daemon thread running...
🛑 Main thread finished!
🔧 Daemon thread running...

 */

//IMPORTANT CONCETP ->constructor me object ka reference kese pass krte h 

/*
class Course {
    String name;

    Course(String name) {
        this.name = name;
    }
}

class Student {
    Course courseRef;  // Course ka reference yahan store hoga

    // Constructor me Course object ka reference receive karenge
    Student(Course c) {
        courseRef = c;
    }

    void printCourse() {
        System.out.println("Student ka course: " + courseRef.name);
    }
}
public class hello {
    public static void main(String[] args) {
        Course course1 = new Course("Java Programming"); // 👈 Course object bana
        Student s1 = new Student(course1);               // 👈 Constructor me course1 pass kiya (reference)
        
        s1.printCourse(); // ➤ Output: Student ka course: Java Programming
    }
}

*/

/*
 * | Step | Code                                               | Kya Ho Raha Hai                                                              |
| ---- | -------------------------------------------------- | ---------------------------------------------------------------------------- |
| 1    | `Course course1 = new Course("Java Programming");` | Ek **Course object** bana aur uska **reference `course1` me** store ho gaya. |
| 2    | `Student s1 = new Student(course1);`               | Student class ke constructor ko **Course ka reference** diya gaya.           |
| 3    | `courseRef = c;`                                   | Student class ne **courseRef me Course object ka address** store kar liya.   |
| 4    | `s1.printCourse();`                                | Student object ne apne andar stored course ka naam print kar diya.           |

 */



                //                                   SYNCHRONIZATION

// without synchronized
/*
class BookTheaterSeat{
	
	int totalSeat =10;
	public void bookSeat(int seats) {
		if(totalSeat>=seats) {
			System.out.println(seats + " seats booked successfully");
			totalSeat = totalSeat - seats;
			System.out.println("Seat left " + totalSeat);
			
		}else {
			System.out.println("sorry seat can not be booked.... ");
			System.out.println("seat left : " + totalSeat);
		}
	}
}

public class hello extends Thread{
	static BookTheaterSeat b;
	int seats;
	public void run() {
		b.bookSeat(seats);
	}
	public static void main(String[] args) {
		b = new BookTheaterSeat();
		
		hello deepak = new hello();
		deepak.seats = 7;
		deepak.start();
		
		hello amit = new hello();
		amit.seats = 6;
		amit.start();
	}
}

/*
 * 6 seats booked successfully
Seat left 4
7 seats booked successfully
Seat left -3
 */




// i) with synchronization method

/*
class BookTheaterSeat{
	
	int totalSeat =10;
 synchronized public void bookSeat(int seats) {
		if(totalSeat>=seats) {
			System.out.println(seats + " seats booked successfully");
			totalSeat = totalSeat - seats;
			System.out.println("Seat left " + totalSeat);
			
		}else {
			System.out.println("sorry seat can not be booked.... ");
			System.out.println("seat left : " + totalSeat);
		}
	}
}

public class hello extends Thread{
	static BookTheaterSeat b;
	int seats;
	public void run() {
		b.bookSeat(seats);
	}
	public static void main(String[] args) {
		b = new BookTheaterSeat();
		
		hello deepak = new hello();
		deepak.seats = 7;
		deepak.start();
		
		hello amit = new hello();
		amit.seats = 6;
		amit.start();
	}
}

*/
/*
 * O/P
 * 7 seats booked successfully
Seat left 3
sorry seat can not be booked.... 
seat left : 3
 */

// ii) with synchronized block -> used when we synchronized particular code no complete code
 //   syntex  ->  synchronized(object reference expression) { } 
/*
class BookTheaterSeat{
	
	int totalSeat =10;
 synchronized public void bookSeat(int seats) {
	 
	 System.out.println(Thread.currentThread().getName());
	 System.out.println(Thread.currentThread().getName());
	
	 synchronized(this) {
			if(totalSeat>=seats) {
				System.out.println(seats + " seats booked successfully");
				totalSeat = totalSeat - seats;
				System.out.println("Seat left " + totalSeat);
				
			}else {
				System.out.println("sorry seat can not be booked.... ");
				System.out.println("seat left : " + totalSeat);
			}
	 }
	 
		 System.out.println(Thread.currentThread().getName());
		 System.out.println(Thread.currentThread().getName());
	}

}

public class hello extends Thread{
	static BookTheaterSeat b;
	int seats;
	public void run() {
		b.bookSeat(seats);
	}
	public static void main(String[] args) {
		b = new BookTheaterSeat();
		
		hello deepak = new hello();
		deepak.seats = 7;
		deepak.start();
		
		hello amit = new hello();
		amit.seats = 6;
		amit.start();
	}
}
*/

/*
Thread-0
Thread-0
7 seats booked successfully
Seat left 3
Thread-0
Thread-0
Thread-1
Thread-1
sorry seat can not be booked.... 
seat left : 3
Thread-1
Thread-1
 */

// without 

/*
 * class Counter{
	int count = 0;
	public void increament() {
		count++;
	}
}

class hello extends Thread{
	 Counter c;
	public hello(Counter c) {
		this.c = c;
	}
	
	public void run() {
		for(int i =1; i<=1000; i++) {
			 c.increament();
		}
	}	
	public static void main(String[] args) throws InterruptedException {
		Counter c1 = new Counter();
		hello t1 = new hello(c1);
		hello t2 = new hello(c1);
		t1.start();
		t2.start();
		
		// Threads ke khatam hone ka wait
        t1.join();
        t2.join();
        System.out.println("Final count: " + c1.count); 
	}
	}
 */


/* M-2
class Counter{
	int count = 0;
	public void increament() {
		count++;
	}
}

class MyThread extends Thread{
	 Counter c;
	public MyThread(Counter c) {
		this.c = c;
	}
	
	public void run() {
		for(int i =1; i<=3; i++) {
			 c.increament();
		}
	}	
	}
	 
class hello{
	public static void main(String[] args) throws InterruptedException {
		Counter c1 = new Counter();
		MyThread t1 = new MyThread(c1);
		MyThread t2 = new MyThread(c1);
		t1.start();
		t2.start();
		
		// Threads ke khatam hone ka wait
        t1.join();
        t2.join();

        System.out.println("Final count: " + c1.count); 
	}
}
*/
/* why use join
 * join() ka matlab:
"main thread ruk jao, jab tak t1 aur t2 apna kaam poora nahi kar lete."
Isse fayda?
Jab tak t1 aur t2 c.increament() nahi kar lete,

System.out.println("Final count...") ruk jata hai.

Isliye output sahi aata hai: Final count: 6

🔸 Jab join() Nahi Likha Hota to:
t1.start() aur t2.start() sirf threads ko bolta hai: "Tum apna kaam karo background me."

Par main thread turant System.out.println() chala deta hai

Us samay tak count increase hi nahi hua hota

Output: Final count: 0
 */


// O/P -> 5 or 6 or 4 vary aana tu exact 6 chahiye lekin vary krta h  

// with synchronized method 

/*
class Counter{
	int count = 0;
	synchronized public void increament() {
		count++;
	}
}

class MyThread extends Thread{
	 Counter c;
	public MyThread(Counter c) {
		this.c = c;
	}
	
	public void run() {
		for(int i =1; i<=2000; i++) {
			 c.increament();
		}
	}	
	}
	 
class hello{
	public static void main(String[] args) throws InterruptedException {
		Counter c1 = new Counter();
		MyThread t1 = new MyThread(c1);
		MyThread t2 = new MyThread(c1);
		t1.start();
		t2.start();
		
		// Threads ke khatam hone ka wait
        t1.join();
        t2.join();

        System.out.println("Final count: " + c1.count); 
	}
}
		 
// final count 4000 fixed No change

*/


// Explicit loacking using ReentrantLock


import java.util.concurrent.locks.ReentrantLock;

/*
 
class Counter{
	int count=0;
	ReentrantLock rnlock = new ReentrantLock();
	
	public void increament() {
		  rnlock.lock();  // must apply lock
		  try {
				count++;			
			}finally {
				rnlock.unlock(); // must apply unlock otherwise occurs deadloack
			}
	}
}

class MyThread extends Thread{
	 Counter c;
	public MyThread(Counter c) {
		this.c = c;
		
	}
	public void run() {
		
		for(int i=1;i<=1000;i++) {
			c.increament();
		}
		
		
	}
}

class hello{
	public static void main(String[] args) throws InterruptedException {
		Counter c1 = new Counter();
		MyThread t1 = new MyThread(c1);
		MyThread t2 = new MyThread(c1);
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Final Count : - " + c1.count);

	}
}

*/
/*
 *  Step-by-Step Execution (Feynman Style):
Counter class में एक ReentrantLock object बनाया गया है।

जब भी कोई thread increment() call करता है:

वह पहले lock.lock() करता है → ताला लग जाता है

फिर count++ safely execute होता है

फिर finally block में lock.unlock() → ताला खुल जाता है

दो threads (t1 और t2) parallel चलते हैं लेकिन एक समय पर केवल एक ही count++ कर सकता है।

इसलिए final output हमेशा 2000 ही होगा (1000 + 1000)
 */

/*
class Reenter{
	
	ReentrantLock rnlock = new ReentrantLock();
	 
	public void outer() {
		rnlock.lock();
		System.out.println(Thread.currentThread().getName() + " outer method");
		  inner();
		  rnlock.unlock();
	}
	public void inner() {
		rnlock.lock();
		System.out.println(Thread.currentThread().getName() + " inner method");
		  rnlock.unlock();
	}
}

class MyThread extends Thread {
	Reenter rn;
	public MyThread(Reenter rn) {
		this.rn =rn;
	}
	public void run() {
		rn.outer();
	}
}

class hello{
	public static void main(String[] args) throws InterruptedException {
		Reenter rn1 = new Reenter();
		MyThread t1 = new MyThread(rn1);
		t1.start();

	}
}
*/

/* same thread lock 2 times and unlock 2 times 
 * Thread-0 outer method
Thread-0 inner method
 */

// trylock()

/*
class ATM extends Thread{
	String name;
	static ReentrantLock rn = new ReentrantLock();
	public ATM(String name) {
		this.name = name;
	}
	
	public void run() {
		System.out.println(name + " trying to Access ATM ");
		 if(rn.tryLock()){
			try {
				System.out.println(name + " Entered in ATM ");
				Thread.sleep(3000); // work for 3 second
				System.out.println(name + " Complete transaction");
			}	
		   catch(Exception e) {
			System.out.println(e);
		   }finally {
			rn.unlock();
            System.out.println(name + " exited ATM  ");
			System.out.println("Lock Released");
	       }
		 }else {
			 System.out.println(name + " found ATM busy and left  ");
		}
	}
}

class hello{
	public static void main(String[] args) {
		ATM t1 = new ATM("Ali");
		ATM t2 = new ATM("khan");
		ATM t3 = new ATM("Rihan");
		t1.start();
		t2.start();
		t3.start();
	}
}
*/




















/*
class tryLock{
	ReentrantLock lock = new ReentrantLock();
	public  void tryLockMethod() {
		lock.lock();
		System.out.println(Thread.currentThread().getName() + " : Lock acquired, doing some work...");
		try {
			 Thread.sleep(5000);
		}catch(Exception e) {
			System.out.println(e);
		} finally {
            lock.unlock(); // Lock chhod diya
            System.out.println("Thread 1: Lock released.");
        }
        try{
        	if(lock.tryLock()) {
        		System.out.println(Thread.currentThread().getName() + " : Lock acquired, doing some work...");
        	}else {
                System.out.println( Thread.currentThread().getName() + " : Lock not available, exiting...");

        }
        }catch(Exception e) {
        	System.out.println(e);
        }
	}
}

class hello extends Thread{
	tryLock tr;
	public hello(tryLock tr) {
		this.tr = tr;
	}
	public void run() {
		tr.tryLockMethod();
	}
	public static void main(String[] args) {
		tryLock t = new tryLock();
		hello h1 = new hello(t);
		hello h2 = new hello(t);
		h1.start();
		h2.start();
		
		
	}

}
*/

import java.util.concurrent.locks.ReentrantReadWriteLock;

/*
class SharedResource {
    int data = 0;
    ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    void readData(String name) {
        lock.readLock().lock(); // Read lock acquire
        try {
            System.out.println(name + " reading data: " + data);
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.readLock().unlock(); // Release read lock
        }
    }

    void writeData(String name, int value) {
        lock.writeLock().lock(); // Write lock acquire
        try {
            System.out.println(name + " writing data: " + value);
            data = value; // Shared data update
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.writeLock().unlock(); // Release write lock
        }
    }
}

// Reader Thread
class ReaderThread extends Thread {
    SharedResource resource;

    ReaderThread(SharedResource resource, String name) {
        super(name);
        this.resource = resource;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            resource.readData(getName());
        }
    }
}

// Writer Thread
class WriterThread extends Thread {
    SharedResource resource;

    WriterThread(SharedResource resource, String name) {
        super(name);
        this.resource = resource;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            resource.writeData(getName(), i);
        }
    }
}

public class hello {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        ReaderThread r1 = new ReaderThread(resource, "Reader-1");
        ReaderThread r2 = new ReaderThread(resource, "Reader-2");
        WriterThread w1 = new WriterThread(resource, "Writer");

        r1.start();
        r2.start();
        w1.start();
    }
}

*/

/*
 
class fairness extends Thread{
	ReentrantLock rn;
	public fairness (ReentrantLock rn) {
		this.rn =rn;
	}
	
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is waiting for lock");
		  rn.lock();
		try {
			System.out.println(Thread.currentThread().getName() + "lock got it");
			Thread.sleep(1000);
		}catch(Exception e) {
			System.out.println(e);
		}finally {
			System.out.println(Thread.currentThread().getName()+ "lock released");
			rn.unlock();
		}
	}
}

class hello{
	public static void main(String[] args) {
		ReentrantLock rnl = new ReentrantLock(true); 
		fairness t1 = new fairness(rnl);
		fairness t2 = new fairness(rnl);
		fairness t3 = new fairness(rnl);
		t1.start();
		t2.start();
		t3.start();
	}
}

*/

/*
 * Even though "waiting" print statements appear in different order — 
 * lock access will still be in the correct order (whoever tried to acquire lock first gets it first).
 */
/*
 Thread-0 is waiting for lock
Thread-0lock got it
Thread-1 is waiting for lock
Thread-2 is waiting for lock
Thread-0lock released
Thread-1lock got it
Thread-1lock released
Thread-2lock got it
Thread-2lock released
 */

/*
class Cup{}
class Biscuit {}


class Amit extends Thread {
	Cup chai;
	Biscuit biscuit;
	Amit(Cup chai, Biscuit biscuit){
		this.chai = chai;
		this.biscuit = biscuit;
	}
	public void run() {
		synchronized (chai) {
			System.out.println("Amit : Chai pakad li");
			try {
				Thread.sleep(1000);
			}catch(Exception e) {
				
			}
			
			System.out.println("Amit : Biscuit ka intezar...");
			
			synchronized(biscuit) {
				System.out.println("Amit : Biscuit bhi mil gya");
			}
			
		}
	}
}

class Sumit extends Thread {
	Cup chai;
	Biscuit biscuit;
	Sumit(Cup chai, Biscuit biscuit){
		this.chai = chai;
		this.biscuit = biscuit;
	}
	public void run() {
		synchronized (biscuit) {
			System.out.println("Sumit : Buiscuit pakad liya");
			try {
				Thread.sleep(1000);
			}catch(Exception e) {
				
			}
			
			System.out.println("Sumit : chai ka intezar...");
			
			synchronized(chai) {
				System.out.println("Sumit : chai bhi mil gya");
			}
			
		}
	}
}

 class hello{
	public static void main(String[] args) {
		Cup chai        = new Cup();
		Biscuit biscuit = new Biscuit();
		
		Amit t1 = new Amit(chai,biscuit);
		Sumit t2 = new Sumit(chai,biscuit);
		t1.start();
		t2.start();
		
	}
}
*/
/*
Amit : Chai pakad li
Sumit : Buiscuit pakad liya
Sumit : chai ka intezar...
Amit : Biscuit ka intezar...

 */

//Note

/*
 * Deadlock ka solution kaafi simple ho sakta hai agar hum kuch basic principles follow karein. Aapke Amit aur Sumit wale code me deadlock **isliye hota hai kyunki dono threads resources (chai & biscuit) ko alag order me lock karte hain.

🔁 Deadlock Avoidance Rule:
"Always acquire the locks in the same order.

✅ 🔧 Solution: Locks ko Same Order me Acquire karo (chai → biscuit)
💡 Fix:
Amit ne chai → biscuit lock kiya tha — sahi tha.

Sumit me bhi chai → biscuit ki order follow karni chahiye.
 */

/*

class Cup {}
class Biscuit {}

class Amit extends Thread {
    Cup chai;
    Biscuit biscuit;

    Amit(Cup chai, Biscuit biscuit) {
        this.chai = chai;
        this.biscuit = biscuit;
    }

    public void run() {
        synchronized (chai) {
            System.out.println("Amit: Chai pakad li");
            try { Thread.sleep(1000); } catch (Exception e) {}
            System.out.println("Amit: Biscuit ka intezaar...");
            synchronized (biscuit) {
                System.out.println("Amit: Biscuit bhi mil gaya");
            }
        }
    }
}

class Sumit extends Thread {
    Cup chai;
    Biscuit biscuit;

    Sumit(Cup chai, Biscuit biscuit) {
        this.chai = chai;
        this.biscuit = biscuit;
    }

    public void run() {
        synchronized (chai) {
            System.out.println("Sumit: Chai pakad li");
            try { Thread.sleep(1000); } catch (Exception e) {}
            System.out.println("Sumit: Biscuit ka intezaar...");
            synchronized (biscuit) {
                System.out.println("Sumit: Biscuit bhi mil gayi");
            }
        }
    }
}


class hello{
	public static void main(String[] args) {
		Cup chai        = new Cup();
		Biscuit biscuit = new Biscuit();
		
		Amit t1 = new Amit(chai,biscuit);
		Sumit t2 = new Sumit(chai,biscuit);
		t1.start();
		t2.start();
		
	}
}
*/
/*
 * Amit: Chai pakad li
Amit: Biscuit ka intezaar...
Amit: Biscuit bhi mil gaya
Sumit: Chai pakad li
Sumit: Biscuit ka intezaar...
Sumit: Biscuit bhi mil gayi

 */

// avoid deadlock using trylock

/*

class Cup {
	final ReentrantLock rnlock = new ReentrantLock();
}

class Biscuit {
	final ReentrantLock rnlock = new ReentrantLock();
}

class Amit extends Thread{
	Cup chai;
	Biscuit biscuit;
	
	Amit(Cup chai, Biscuit biscuit){
		this.chai = chai;
		this.biscuit = biscuit;
	}
	
	public void run() {
		while(true) {
			if(chai.rnlock.tryLock()) {
				try {
					System.out.println("Amit: chai pakad li ");
					try {
						Thread.sleep(1000);
					}
				catch(Exception e) {
				}	
				
				System.out.println("Amit: Biscuit ka intezar...");
			if(biscuit.rnlock.tryLock()) {
				try {
				System.out.println("Amit : buiscuit bhi mil gya");
				break; // Success : exit loop
				} finally {
					biscuit.rnlock.unlock();
				}
			}
		  } finally {
			  chai.rnlock.unlock();
		    } 
		  }
				// retry after small pause
			try {
				Thread.sleep(500);
			}catch(Exception e) {
				
			}
			}
		}
	}


class Sumit extends Thread{
	Cup chai;
	Biscuit biscuit;
	
	Sumit(Cup chai, Biscuit biscuit){
		this.chai = chai;
		this.biscuit = biscuit;
	}
	
	public void run() {
		while(true) {
			if(chai.rnlock.tryLock()) {
				try {
					System.out.println("Sumit: biscuit pakad li ");
					try {
						Thread.sleep(1000);
					}
				catch(Exception e) {
				}	
				
				System.out.println("Sumit: chai ka intezar...");
			if(biscuit.rnlock.tryLock()) {
				try {
				System.out.println("Sumit : chai bhi mil gya");
				break; // Success : exit loop
				} finally {
					biscuit.rnlock.unlock();
				}
			}
		  } finally {
			  chai.rnlock.unlock();
		    } 
		  }
				// retry after small pause
			try {
				Thread.sleep(500);
			}catch(Exception e) {
				
			}
			}
		}
}


class hello{
	public static void main(String[] args) {
		Cup chai = new Cup();
		Biscuit biscuit = new Biscuit();
		
		Amit t1 = new Amit(chai, biscuit);
		Sumit t2 = new Sumit(chai, biscuit);
		
		t1.start();
		t2.start();
	}
}

*/

/*
Amit: chai pakad li 
Amit: Biscuit ka intezar...
Amit : buiscuit bhi mil gya
Sumit: biscuit pakad li 
Sumit: chai ka intezar...
Sumit : chai bhi mil gya
 */

//                                               wait notify

/*
 * wait() = Thread so gaya

notify() = Sirf ek uthao

notifyAll() = Sab uthao

Use notifyAll() when more than one thread is waiting, and you want all to resume
 */

/*
class Classroom {
	synchronized void waitForTeacher() {
		System.out.println("Student : Waiting for teacher ...");
	    try {
	    	wait(); // student wait
	    } catch(Exception e) {
	    	e.printStackTrace();
	    }
	    System.out.println("Student: Got signal, starting study ");
	}
	synchronized void teacherArrived() {
		System.out.println("Teacher I am here Wake up students ");
		notify(); // signal send to student to wake up
	}
}

class Student extends Thread{
	Classroom room;
	Student(Classroom room){
		this.room = room;
	}
	public void run() {
		room.waitForTeacher();
	}
}

class Teacher extends Thread{
	Classroom room;
	
	Teacher(Classroom room){
		this.room = room;
	}
	
	public void run() {
		try {
			Thread.sleep(1000);// teacher comes late 
		}catch(Exception e) {
			
		}
		room.teacherArrived();
	}
}

class hello {
	public static void main(String[] args) {
		Classroom room = new Classroom();
		
		Student t1 = new Student(room);
		Teacher t2 = new Teacher(room);
		t1.start();
		t2.start();
		
	}
}
*/

/*
 * Student : Waiting for teacher ...
Teacher I am here Wake up students 
Student: Got signal, starting study
 */

/*
class SharedResources{
	synchronized void waitForSignal() {
		System.out.println(Thread.currentThread().getName() + " is waiting");
	    try {
	    	wait();
	    } catch(Exception e) {
	    	}
	    System.out.println(Thread.currentThread().getName() + " got notified");
	}
	synchronized void sendSignalToAll() {
		System.out.println("Notifier: Sending signal to all waiting thread");
		notifyAll();
	}
}

class WaitingThread extends Thread{
	SharedResources resources;
	
	WaitingThread(SharedResources resources, String name){
		super(name);
		this.resources = resources;
	}
	
	public void run() {
		resources.waitForSignal();
	}
}

class NotifierThread extends Thread {
	SharedResources resources;
	
	NotifierThread(SharedResources resources){
		this.resources = resources;
	}
	
	public void run() {
		try {
			Thread.sleep(2000);// Delay so that all threads go into wait
		}catch(Exception e) {
			
		}
		resources.sendSignalToAll();// notifyAll() called
	}
}

class Threadbasics{
	public static void main(String[] args) {
		SharedResources resources = new SharedResources();
		
		// create 3 waiting threads 
		
		WaitingThread t1  = new WaitingThread(resources,"Student1");
		WaitingThread t2  = new WaitingThread(resources,"Student2");
		WaitingThread t3  = new WaitingThread(resources,"Student3");
		
		t1.start();
		t2.start();
		t3.start();
		
		// Notifier thread
		NotifierThread notifier = new NotifierThread(resources);
		notifier.start();
	}
}

*/
/*
 * Student1 is waiting
Student2 is waiting
Student3 is waiting
Notifier: Sending signal to all waiting thread
Student1 got notified
Student3 got notified
Student2 got notified
 */






























	
















