package com.jtc;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/*
1. Executor Kya Hai? (Feynman Style)
Socho tum ek manager ho (Executor), jiske paas kaam (task) aata hai.
Tum khud kaam nahi karte – tum bas decide karte ho:
Kaun kaam kare?
Kab kaam kare?
Kitne log kaam karein?
*/

/*

class MyTask implements Runnable{
	public void run() {
		System.out.println(Thread.currentThread().getName() + "Task is running");
	}
}


public class MyExecutor {
     public static void main(String[] args) {
		// step 1 create task
    	MyTask task1 = new MyTask();
    	MyTask task2 = new MyTask();
    	
    	// step 2 create executor(single thread)
    	Executor executor = Executors.newSingleThreadExecutor();
    	
    	// step 3 submit tasks to executor
    	executor.execute(task1);
    	executor.execute(task2);
	}
}

*/

/*
 * pool-1-thread-1: Task is running...
pool-1-thread-1: Task is running...
 */

/*
 * ❌ 2. Same Code Without Using Executor
Agar hum Executor use nahi karein, toh har task ke liye manually thread banana padega,
jaise:
class MyTask implements Runnable {
public void run() {
System.out.println(Thread.currentThread().getName() + ": Task is running...");
}
}
public class WithoutExecutorExample {
public static void main(String[] args) {
// Step 1: Create task
MyTask task1 = new MyTask();
MyTask task2 = new MyTask();
// Step 2: Create and start thread manually
Thread thread1 = new Thread(task1);
Thread thread2 = new Thread(task2);
thread1.start();
thread2.start();
}
}
 */


// Executor  service
import java.util.concurrent.ExecutorService;

/*

class MyTask implements Runnable{
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is running   task");
		
	}
	
}

public class MyExecutor{
	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(2);
		MyTask task1 = new MyTask();
		MyTask task2 = new MyTask();
		MyTask task3= new MyTask();
	
		service.submit(task1);
		service.submit(task2);
		service.submit(task3);
		
		service.shutdown();
	}
}

*/


//                   FixedThreadPool(n)
/*

class MyTask implements Runnable{
	private String name;
	public MyTask(String name) {
		this.name = name;
		}
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is executing" + name );
		try {
			Thread.sleep(2000);
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println(name + "completed");
		
	}
}

public class MyExecutor{
	public static void main(String[] args) {
		ExecutorService service  = Executors.newFixedThreadPool(3);
		for (int i =1; i<=6; i++) {
			MyTask task = new MyTask("Task- " + i);
			service.submit(task);
		}
		service.shutdown();
	}
}

*/

// CachedThreadPool

/*
class MyTask implements Runnable{
	private String name;
	public MyTask(String name) {
		this.name = name;
		}
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is executing" + name );
		try {
			Thread.sleep(2000);
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println(name + "completed");
		
	}
}

public class MyExecutor{
	public static void main(String[] args) {
		ExecutorService service  = Executors.newCachedThreadPool();
		for (int i =1; i<=4; i++) {
			MyTask task = new MyTask("Task- " + i);
			service.submit(task);
		}
		service.shutdown();
	}
}

*/

import java.util.concurrent.Future;

//       Callable and future
/*
class MyTask implements Callable<String>{
	
	public String call() throws Exception {
		return Thread.currentThread().getName() + " Task Completed";
	}
}


class MyExecutor {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// Step 1: Create ExecutorService
		ExecutorService service = Executors.newSingleThreadExecutor();
		
		// Step 2: Create task
		MyTask task = new MyTask();
		
		// Step 3 : submit task and get Future
		Future<String> result = service.submit(task);
		
		// Step 4 : Get the result from Future ye wait krega jab tak result ready na ho
		String output = result.get(); //
		System.out.println("Output: " + output);
		
		// Step 5 : Shutdown service
		service.shutdown();
	}
}
*/

/*
class SumTask implements Callable<Integer> {
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        return sum;  // returning result
    }
}

 class MyExecutor {
    public static void main(String[] args) throws Exception {
        // Step 1: Create ExecutorService
        ExecutorService service = Executors.newSingleThreadExecutor();

        // Step 2: Create task
        SumTask task = new SumTask();

        // Step 3: Submit task and get result using Future
        Future<Integer> result = service.submit(task);

        // Step 4: Get the result
        Integer sum = result.get();  // waits until result is ready

        // Step 5: Print the result
        System.out.println("Sum from 1 to 100 is: " + sum);

        // Step 6: Shutdown the executor
        service.shutdown();
    }
}

*/






















































































