package com.jtc;


// Without volatile (Solution)

/*
class SharedData {
    boolean flag = false; // NOT volatile
}

class Worker extends Thread {
    SharedData data;

    Worker(String name, SharedData d) {
        super(name);
        data = d;
    }

    public void run() {
        System.out.println(getName() + ": Waiting for flag...");
        while (!data.flag) {
            // busy wait
        }
        System.out.println(getName() + ": Flag is true!");
    }
}

public class MyVolatile {
    public static void main(String[] args) throws InterruptedException {
        SharedData data = new SharedData();

        Worker w1 = new Worker("Worker-1", data);
        Worker w2 = new Worker("Worker-2", data);

        w1.start();
        w2.start();

        Thread.sleep(2000);
        System.out.println("Main: Changing flag to true");
        data.flag = true;
    }
}

*/
/*
 * Worker-1: Waiting for flag...
Worker-2: Waiting for flag...
Main: Changing flag to true

 */
/*
 * Main Memory:   flag=false   → Main thread changes to true
Thread-1 cache: flag=false  ❌
Thread-2 cache: flag=false  ❌

 */

// With volatile (Solution)

/*
class SharedData {
    volatile boolean flag = false; // ✅ volatile added
}

class Worker extends Thread {
    SharedData data;

    Worker(String name, SharedData d) {
        super(name);
        data = d;
    }

    public void run() {
        System.out.println(getName() + ": Waiting for flag...");
        while (!data.flag) {
            // busy wait
        }
        System.out.println(getName() + ": Flag is true!");
    }
}

public class MyVolatile {
    public static void main(String[] args) throws InterruptedException {
        SharedData data = new SharedData();

        Worker w1 = new Worker("Worker-1", data);
        Worker w2 = new Worker("Worker-2", data);

        w1.start();
        w2.start();

        Thread.sleep(2000);
        System.out.println("Main: Changing flag to true");
        data.flag = true; // visible to both workers immediately
    }
}
*/
































