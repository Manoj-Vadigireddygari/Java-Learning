package DesignPatterns;

import java.io.Serial;
import java.io.Serializable;

public class Singleton implements Cloneable, Serializable {

    private static Singleton instance;
    private Singleton() {
        if (instance != null) {
            throw new RuntimeException("Singleton instance has already been created");
        }
    }
     public static Singleton getInstance(){

            if(instance == null){

                synchronized (Singleton.class){
                    if(instance == null){
                        instance = new Singleton();
                    }
                }
            }
            return instance;
        }

     protected Object clone() throws CloneNotSupportedException  {

        throw  new CloneNotSupportedException();
     }

     @Serial
     private Object readResolve() {

        return instance;
     }

     public static void main(String[] args) throws CloneNotSupportedException {

        Singleton singleton = Singleton.getInstance();

        System.out.println(singleton);
     }
}
