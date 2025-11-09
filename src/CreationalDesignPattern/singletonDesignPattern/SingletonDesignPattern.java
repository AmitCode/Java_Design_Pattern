package CreationalDesignPattern.singletonDesignPattern;

import java.io.*;
import java.lang.reflect.Constructor;
import java.util.SortedMap;

public class SingletonDesignPattern {
    public static void main(String[] args) throws Exception {
        SingletonClass singletonClass = SingletonClass.getSingletonClassObject();
//        SingletonClass singletonClass2 = SingletonClass.getSingletonClassObject();

        System.out.println("Singleton Design Pattern demo: " + singletonClass.hashCode());

//        Thread thread1 = new Thread(SingletonClass.getSingletonClassObject());
//        Thread thread2 = new Thread(SingletonClass.getSingletonClassObject());
//        thread1.setName("Thread1");
//        thread2.setName("Thread2");
//        thread1.start();
//        thread2.start();

       /* Runnable task = () -> {
            SingletonClass singleton = SingletonClass.getSingletonClassObject();
            System.out.println(Thread.currentThread().getName() + " -> Instance hashCode: " + singleton.hashCode());
        };

        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        thread1.start();
        thread2.start();*/
        //  Breaking Singleton Design Pattern.
        //1. Reflection
        /*Constructor<SingletonClass> constructor = SingletonClass.class.getDeclaredConstructor();
        constructor.setAccessible(true);//Making private constructor to Public
        SingletonClass singletonClass1 = constructor.newInstance();
        System.out.println("Singleton Design Pattern Reflection API: "+ singletonClass1.hashCode() );*/
        //Solution:-
        //1.If object is already exist then throw IllegalStateException else return create new object
        // and return it.
        //2.Use Enum
        // 2. Serialization / Deserialization

        /*ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("abc.oj"));
        outputStream.writeObject(singletonClass);
        outputStream.close();
        ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("abc.oj"));
        SingletonClass ob = (SingletonClass) inputStream.readObject();
        System.out.println("Singleton Design Pattern Serialization / Deserialization: "+ ob.hashCode() );*/
        //Solution:-
        //Implement readResolve() method.

        //Using Object cloning.

        SingletonClass singletonClass1 = (SingletonClass) singletonClass.clone();
        System.out.println("Singleton Design Pattern Object cloning: " + singletonClass1.hashCode());

    }
}
