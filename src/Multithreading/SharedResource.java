package Multithreading;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    private Queue<Integer> sharedBuffer;

    private int bufferSize;

    public SharedResource(int bufferSize){
        this.sharedBuffer = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void produce(int item) throws InterruptedException {

        while(sharedBuffer.size() == bufferSize){

            System.out.println("Buffer is full, Producer is waiting for the Consumer");
            wait();
        }

        sharedBuffer.add(item);

        System.out.println("Producer produced item: " + item);
        notify();
    }

    public synchronized void consume() throws InterruptedException {
        while(sharedBuffer.isEmpty()){
            System.out.println("Buffer is empty, Consumer is waiting for the producer ");
            wait();
        }

      int item =  sharedBuffer.poll();
        System.out.println("Consumer consumed item: " + item);
        notify();
    }

}
