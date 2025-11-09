package CreationalDesignPattern.factoryDesignPattern;

import java.sql.Connection;

public class FactoryDesignPattern {
    public static void main(String[] args) {
        BankingApplication application = BankingAccountFactory.
                getBankingApplication("Default");
        application.getAccountInfo();
        BankingApplication application2 = BankingAccountFactory.
                getBankingApplication("AccountWit500");
        application2.getAccountInfo();
        //Connection connection = java.sql.DriverManager.getConnection();
    }
}
