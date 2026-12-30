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
        BigDecimal result = amount.subtract(getBalance()) ;
        if (result.compareTo(BigDecimal.valueOf(100.00)) >= 0){
        super.withdraw(n, amount);
        BigDecimal lastAmount = calculateInterest(amount) ;
        BigDecimal s = getBalance().subtract(lastAmount) ;
        setBalance(s);
        }else {
            throw new RuntimeException("Số dư sau khi giao dịch < 1000.00") ;
        }
    }
    public BigDecimal calculateInterest (BigDecimal amount ) {
        BigDecimal result = amount.multiply(BigDecimal.valueOf(0.05)) ;
        return result  ;
    }

}
