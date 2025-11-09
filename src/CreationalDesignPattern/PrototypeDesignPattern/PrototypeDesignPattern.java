package CreationalDesignPattern.PrototypeDesignPattern;

import javax.xml.crypto.Data;

public class PrototypeDesignPattern {
    //The Prototype design patter basically give the concept of creating the object via
    // cloning rather than creating new one each time.
    public static void main(String[] args) {
        DatabaseConnectionClass connectionClass = new DatabaseConnectionClass();
        connectionClass.setDbUrl("DBURL.com");
        connectionClass.setUserName("AmitCode");
        connectionClass.setLoadConnection("Connection is Loaded");
        System.out.println(connectionClass);

        DatabaseConnectionClass connectionClass2 = null;
        try{
            connectionClass2  = (DatabaseConnectionClass) connectionClass.clone(connectionClass);
            System.out.println(connectionClass2);
        }catch (CloneNotSupportedException ex){
            System.out.println("{PrototypeDesignPattern}- [mainMethod] - EX- " +ex.getMessage());
            ex.printStackTrace();
        }

        //Note both objects will have different hash code that means both have different memory location.
    }
}
