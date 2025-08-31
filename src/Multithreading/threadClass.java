package Multithreading;

public class threadClass implements Runnable {

    @Override
    public void run() {

        for(int i=0;i<10;i++){

              try {
                Thread.sleep(1000);
                  System.out.println("Thread Name = " + Thread.currentThread().getName());
              }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
            catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }


    public static void main(String[] args) {

       Thread t = new Thread(new threadClass());
       Thread t1 = new Thread(new threadClass());

        t.start();
        t1.start();

    }
}
