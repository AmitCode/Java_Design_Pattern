package CreationalDesignPattern.factoryDesignPattern;

public class DefaultAccount implements BankingApplication {
    private double balance;
    private String accountType;

    public DefaultAccount() {
        this.balance = 000;
        this.accountType = "Default Account";
    }

    @Override
    public void getAccountInfo() {
        System.out.println("Account Type: " + this.accountType + " Balance: " + this.balance);
    }
}
