package JavaCore_OOP.PaymentManagementSystem;

import java.math.BigDecimal;

public interface PaymentMethod {
    void pay (BigDecimal amount ) ;
    BigDecimal calculateFee ( BigDecimal amount ) ;
    String getPaymentName () ;
}
