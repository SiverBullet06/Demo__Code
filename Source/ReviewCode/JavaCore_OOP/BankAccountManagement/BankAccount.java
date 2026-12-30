package JavaCore_OOP.BankAccountManagement;

import java.math.BigDecimal;
import java.util.Scanner ;
public class BankAccount {
    protected String accountNumber ;
    protected String ownerName ;
    protected BigDecimal balance ;
    protected boolean active ;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    protected void setBalance(BigDecimal balance) {
        if (balance != null && balance.compareTo(BigDecimal.ZERO) >= 0) {
        this.balance = balance;
        }
        else {
            throw new RuntimeException("Số dư khởi tạo không được bé hơn 0") ;
        }
    }

    public boolean getisActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public BankAccount () {}
    public BankAccount ( String accountNumber , String ownerName , BigDecimal balance , boolean active ) {
        this.accountNumber = accountNumber ;
        this.ownerName = ownerName ;
        this.balance =  balance ;
        this.active = active ;
    }
    public void deposit ( int n  , BigDecimal amount) {
        System.out.println("Số tiền bạn nạp vào là "+amount);
        BigDecimal momentAmount = getBalance();
        if ( momentAmount == null || momentAmount.compareTo(BigDecimal.ZERO) <= 0  ) {
            throw new RuntimeException("Số tiền nạp vào không được nhỏ hơn 0") ;
        }
        if ( n == 1 ) {
            momentAmount = momentAmount.add(amount);
        }
        setBalance(momentAmount);
        System.out.println("Số dư hiện tại là : " + getBalance() );
    }
    public void withdraw( int n , BigDecimal amount) {
        BigDecimal momentAmount = getBalance();
            System.out.println("Nhấn '1'.Tiếp tục nếu bạn muốn rút số tiền hiện tại\n'2'Nếu bạn muốn hoàn tác thủ tục ");
            if ( n != 1 && ( momentAmount == null || momentAmount.compareTo(BigDecimal.ZERO) <= 0 ) ) {
                    throw new RuntimeException("Số tiền nạp vào không được nhỏ hơn 0") ;
            } else if (amount.compareTo(momentAmount)>0) {
                throw  new RuntimeException("Tài khoản không đủ số dư để rút") ;
            } else  {
                momentAmount = momentAmount.subtract(amount) ;
            }
           setBalance(momentAmount);
        System.out.println("Số dư hiện tại là : " + getBalance() );

    }
    public BigDecimal getBalance () {
        return this.balance ;
    }
    public boolean lockAccount () {
        if (active) {
            active = false ;
        }
        return active ;
    }
//
//    public void isActive () {
//        if ()
//    }
    public void displayInfor () {
        System.out.println("Thông tin tài khoản : ");
        System.out.println("Mã tài khoản :"+accountNumber+" Tên chủ sở hữu :"+ownerName+" Số dư :"+balance+" Trạng thái tài khoản hiện tại :"+active);
    }
    public boolean mathesDecision () {
        boolean check = false ;
        BigDecimal nowAmount = getBalance()  ;
            if (nowAmount.compareTo(BigDecimal.valueOf(1000.00))>=0 ) {
                check = true     ;
            }
            System.out.println("Số dư tối thiểu sau khi giao dịch >1000.00đ");
        return check;
    }

}
