package serializationAndDerialization;

import java.io.*;
import java.util.Arrays;

/*Serialization in java is a process of converting the java object into a byte stream.
* why:
*   1.To transfer the data from on server to another server.
*   2.To transfer from on machine to another machine.
*   3.To store in DB,file and cache.
*   4.Deep cloning.
*   5.Pass between JVMs.
*   6.Transfer between networks.
* ------> Serializable interface(marker interface) help java to provide serialization.*/
public class Serialization {
    //throws is a keyword used with method signature to denote that this method can throw these exception.
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DemoClass demoClass = new DemoClass(101, "Amit Kumar Pandey",
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));

        ObjectOutputStream oops = new ObjectOutputStream(new FileOutputStream("amit.txt"));
        oops.writeObject(demoClass);
        oops.close();
        System.out.println("Serialization finished");
        System.out.println(demoClass.toString());
        Deserialization.main(new String[] {"gsdhf"});
        DemoClass.staticNum = 374567;
        System.out.println("Deserialization finished");
        //System.out.println(demoClass.toString());
    }
}
