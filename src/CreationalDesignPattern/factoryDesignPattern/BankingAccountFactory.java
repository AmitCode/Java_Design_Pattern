package CreationalDesignPattern.factoryDesignPattern;
//This is an example of method factory design pattern.
public class BankingAccountFactory {
    public static BankingApplication getBankingApplication(String accountType) {
        if (accountType.equalsIgnoreCase("Default")) {
            return new DefaultAccount();
        } else if (accountType.equalsIgnoreCase("AccountWit500")) {
            return new AccountWith500();
        }
        return null;
    }

    /*public static BankingApplication getBankingApplication(Object account) {
     *//*if(accountType.equalsIgnoreCase("Default")) {
            return new DefaultAccount();
        }else if(accountType.equalsIgnoreCase("AccountWit500")) {
            return new AccountWith500();
        }*//*
        return new account.getClass();
    }*/
}
