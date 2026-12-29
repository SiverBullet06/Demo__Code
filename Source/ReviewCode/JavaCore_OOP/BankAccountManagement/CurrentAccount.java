package JavaCore_OOP.BankAccountManagement;

import java.math.BigDecimal;

public class CurrentAccount extends BankAccount{
    private BigDecimal overdraftLimit ;

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(BigDecimal overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public CurrentAccount () {}
    public CurrentAccount ( String accountNumber , String ownerName , BigDecimal balance , boolean active , BigDecimal overdraftLimit ) {
        super(accountNumber , ownerName , balance , active);
        this.overdraftLimit = overdraftLimit ;
    }

    @Override
    public void withdraw(int n, BigDecimal amount) {
        BigDecimal nowAmount = getBalance() ;
        BigDecimal maxAvailable = nowAmount.add(amount) ;

        if ( amount.compareTo(maxAvailable) > 0 ) {
            throw new IllegalArgumentException("Vượt quá hạn mức thấu chi!");
        }
        super.withdraw(n, amount);
    }
}
