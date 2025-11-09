package CreationalDesignPattern.factoryDesignPattern;

public class AccountWith500 implements BankingApplication {
    private double balance;
    private String accountType;

    public AccountWith500() {
        this.balance = 500;
        this.accountType = "Account with 500 minimum balance";
    }

    @Override
    public void getAccountInfo() {
        System.out.println("Account Type: " + this.accountType + " Balance: " + this.balance);
    }
}
