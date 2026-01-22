package CreationalDesignPattern.factoryDesignPattern;

public class BankingApplicationWith500Bal implements ObjectFactory {
    @Override
    public BankingApplication createBankingApplication() {
        return new AccountWith500();
    }
}
