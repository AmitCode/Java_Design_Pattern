package CreationalDesignPattern.factoryDesignPattern;

public class BankingApplicationWithZeroBal implements ObjectFactory {
    @Override
    public BankingApplication createBankingApplication() {
        return new DefaultAccount();
    }
}
