package serializationAndDerialization;

import java.io.Serializable;
import java.util.List;

public class DemoClass implements Serializable {
    private int privateNum = 25464;//No effect
    // Serialization bypass the access control because it uses reflection api not access modifier.
    static int staticNum = 25464;//Not serialized and will not be stored in the file,
    // JVM uses current class value.
    final int finalNum = 8375;//No effect
    // Serialization bypass the access control because it uses reflection api not access modifier.
    transient int transientNum = 872634;//Not serialized and will not be stored in the file,
    // default value is null.
    int num;
    String name;
    List<Integer> numbers;

    public  DemoClass(int num, String name, List<Integer> numbers) {
        this.num = num;
        this.name = name;
        this.numbers = numbers;
    }

    @Override
    public String toString() {
        return "Num: " + num + ", Name: " + name + ", Numbers: " + numbers + ", Static Num: " + staticNum
                + ", FinalNum: " + finalNum + "Private Num: " + privateNum + "Transient Num: " + transientNum;
    }
}
