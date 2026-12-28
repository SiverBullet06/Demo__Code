package JavaCore_OOP.BankAccountManagement;

import java.math.BigDecimal;

public class SavingsAccount extends BankAccount{
    private BigDecimal interestRate ;

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public SavingsAccount () {

    }
    public SavingsAccount (String accountNumber , String ownerName , BigDecimal balance , Boolean active , BigDecimal interestRate  ) {
        super(accountNumber , ownerName , balance , active);
        this.interestRate = interestRate ;
    }

    @Override
    public void withdraw(int n, BigDecimal amount) {
        super.withdraw(n, amount);
    }
    public BigDecimal calculateInterest (BigDecimal amount ) {
        BigDecimal result = amount.multiply(BigDecimal.valueOf(0.05)) ;
        return result  ;
    }

}
