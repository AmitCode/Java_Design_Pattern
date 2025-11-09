package CreationalDesignPattern.PrototypeDesignPattern;

import javax.xml.crypto.Data;

public class DatabaseConnectionClass implements Cloneable{
    private String dbUrl;
    private String userName;
    private String loadConnection;


    public String getDbUrl() {
        return dbUrl;
    }

    public void setDbUrl(String dbUrl) {
        this.dbUrl = dbUrl;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getLoadConnection() {
        return loadConnection;
    }

    public void setLoadConnection(String loadConnection) {
        this.loadConnection = loadConnection;
    }

    @Override
    public String toString() {
        return "dbUrl=" + dbUrl + ", userName=" + userName + "Loan Connection "
                + this.loadConnection +  "hashCode: " + this.hashCode();
    }


    protected Object clone(DatabaseConnectionClass connectionClass) throws CloneNotSupportedException {
        //return super.clone();----->This is shallow copy that means changes is on object may reflect
        // in another.
        //for deep copy.

        DatabaseConnectionClass clonedClass = new DatabaseConnectionClass();
        clonedClass.setDbUrl(connectionClass.getDbUrl());
        connectionClass.setUserName(connectionClass.getUserName());
        connectionClass.setLoadConnection(connectionClass.getLoadConnection());
        return  clonedClass;
    }
}
