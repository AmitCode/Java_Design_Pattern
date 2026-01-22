package CreationalDesignPattern.factoryDesignPattern;

import java.sql.Connection;

public class FactoryDesignPattern {
    public static void main(String[] args) {
//        BankingApplication application = BankingAccountFactory.
//                getBankingApplication("Default");
        BankingApplication application = new BankingApplicationWithZeroBal().createBankingApplication();

        application.getAccountInfo();
        /*BankingApplication application2 = BankingAccountFactory.
                getBankingApplication("AccountWit500");*/
        BankingApplication application2 = new BankingApplicationWith500Bal()
                .createBankingApplication();


        application2.getAccountInfo();
        //Connection connection = java.sql.DriverManager.getConnection();
    }
}
