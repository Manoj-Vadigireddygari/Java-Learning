package Multithreading;

public class ProducerConsumerLearning {

    public static void main(String[] args) throws InterruptedException {

        SharedResource sharedresource = new SharedResource(3);

        Thread producerThread = new Thread(()->{
            try{
                for(int i = 0; i < 6; i++){
                    sharedresource.produce(i);
                }

            } catch(Exception e){

            }
        });
        Thread consumerThread = new Thread(()->{

            try{
                for(int i = 0; i < 6; i++){
                    sharedresource.consume();
                }
            }catch (Exception e){

            }
        });

        producerThread.start();
        consumerThread.start();
    }
}
