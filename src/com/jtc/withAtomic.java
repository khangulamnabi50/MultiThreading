package com.jtc;


//Atomic Classes -> ek thread ya tu completly successfull hoga ya unsuccesfull hoga 
              //    ek time pr ek hi thread execute hoga 

import java.util.concurrent.atomic.AtomicInteger;
/*
class AtomicCounter {
    AtomicInteger count = new AtomicInteger(0);

    void increment() {
        count.incrementAndGet(); // Thread-safe increment
    }
}

// Thread class banayi jo directly Thread extend karti hai
class MyThread extends Thread {
    AtomicCounter counter;

    MyThread(AtomicCounter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}

public class withAtomic {
    public static void main(String[] args) throws InterruptedException {
        AtomicCounter counter = new AtomicCounter();

        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.count);
    }
}

// using atomic classes output is fixed 2000 with normal operation output is vary

*/

/*
 class AtomicCounter extends Thread {
   private AtomicInteger counter;
   public AtomicCounter(AtomicInteger counter) {
	   this.counter = counter;
   }
   
   public void run() {
	   for(int i =1; i<=5;i++) {
		   int value = counter.incrementAndGet();
		   System.out.println(Thread.currentThread().getName()+" -> Counter " + value);
		   try {
			   Thread.sleep(1000);
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
	   }
   }

}


public class withAtomic{
	public static void main(String[] args) {
		AtomicInteger counter = new AtomicInteger(0);
		
		AtomicCounter t1 = new AtomicCounter(counter);
		AtomicCounter t2 = new AtomicCounter(counter);
		
		t1.start();
		t2.start();
		
	}
}

*/