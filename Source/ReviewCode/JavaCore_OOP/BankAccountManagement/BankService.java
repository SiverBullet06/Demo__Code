package JavaCore_OOP.BankAccountManagement;


import java.math.BigDecimal;

public class BankService {


    public void checkThisOne (BankAccount fromAccount , BankAccount toAccount , BigDecimal amount ) {
        // kiểm tra tài khoản tồn tại
        if ( fromAccount == null || toAccount == null ) {
            throw new RuntimeException("Account not found ") ;
        }
        // kiểm tra tài khoản nguồn và đích có tồn tại không
        if ( fromAccount.getAccountNumber().equalsIgnoreCase(toAccount.getAccountNumber())) {
            throw  new RuntimeException("Account was duplicated ") ;
        }
        // kieemer tra trạng thái tài khoản
        if ( !fromAccount.getisActive() || !toAccount.getisActive()) {
            throw  new RuntimeException("Account was locked by Admin ") ;
        }
        // kiểm tra tính hợp lệ của số tiền  ?
        try {
            if ( amount.compareTo(BigDecimal.ZERO)<= 0){
                System.out.println("Vui lòng nhập số tiền lớn hơn 0");
            }
        }catch (Exception e ) {
            System.out.println("Xử lí số tiền ..........");
        }

    }

    public void transfer ( int  n  , BankAccount fromAccount , BankAccount toAccount , BigDecimal amount ) {
        checkThisOne(fromAccount , toAccount , amount);
        System.out.println("Điều kiện tài khoản hợp lệ .......");
            System.out.println("Đang thực hiện giao dịch chuyển tiền ...... ");
            try {
                    fromAccount.withdraw(n, amount);
                    toAccount.deposit(n , amount);
                System.out.println("Số dư của tài khoản "+fromAccount.getAccountNumber()+"hiện tại :"+fromAccount.getBalance());

            }catch (Exception e ) {
                System.out.println("Hoàn tác giao dịch ...");
            }
    }
}
