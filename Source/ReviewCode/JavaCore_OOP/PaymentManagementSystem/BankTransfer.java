package JavaCore_OOP.PaymentManagementSystem;

import JavaCore_OOP.BankAccountManagement.BankAccount;

import java.math.BigDecimal;

public class BankTransfer implements PaymentMethod {

    private BankAccount bankAccount  ;

    public BankTransfer(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void pay(BigDecimal amount) {
        BigDecimal fee = calculateFee(amount) ;
        BigDecimal total = amount.add(fee) ;
        System.out.println("Tổng phí giao dịch :"+total);
        if (!bankAccount.getisActive()) {
            throw new RuntimeException("Tài khoản đang bị khóa , không thể thực hiện yêu cầu giao dịch !") ;
        }
        bankAccount.withdraw(total );
    }

    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        System.out.println("Phí tài khoản dịch 1%  ");
        BigDecimal fee = amount.multiply(BigDecimal.valueOf(0.01)) ;
        return  fee ;
    }

    @Override
    public String getPaymentName() {
        return "";
    }
}
