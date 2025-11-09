package CreationalDesignPattern.singletonDesignPattern;

import java.io.Serializable;

public class SingletonClass implements Serializable, Cloneable {
    //A Singleton Class can have only one class.
    //Constructor should have private constructor.
    //There should be a method that will create the constructor once.

    /*@Override
    public void run() {
        System.out.println("Thread : " + Thread.currentThread().getName() +
                " is running : SingletonClass hasCode: " + singletonClass.hashCode());
    }*/

    private static SingletonClass singletonClass;

    private SingletonClass() {
        /*if(singletonClass != null){
            throw new RuntimeException("Singleton Class already exists");
        } Do this in-case preventing the new object creation using reflection api */
    }

    //Lazy way of object creation.
    public static SingletonClass getSingletonClassObject() {
        //Problem as the method is not synchronized this can lead that two running thread can create
        // two instances.

        /*if(singletonClass == null){
            singletonClass = new SingletonClass();
        }*/
        synchronized (SingletonClass.class) {
            if (singletonClass == null) {
                singletonClass = new SingletonClass();
            }
        }

        return singletonClass;
    }

//    private static SingletonClass singletonClass = new SingletonClass();
//    public static SingletonClass getSingletonClassObjectEagerWay(){
//        return singletonClass;
//    }

    //Use this to prevent creating new object using Serialization / Deserialization
    //
    public Object readResolve() {
        return singletonClass;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return singletonClass;
    }
}
