package serializationAndDerialization;

import java.io.*;
/*Deserialization is the reverse process of serialization that means it is the process of converting
* the byte stream into the java object.*/
public class Deserialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("amit.txt"));
        DemoClass demoClass = (DemoClass) ois.readObject();
        System.out.println(demoClass.toString());
    }
}
