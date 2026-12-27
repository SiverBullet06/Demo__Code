package JavaCore_OOP.BankAccountManagement;

import java.math.BigDecimal;
import java.util.Scanner;

public class main {
    public static void main ( String [] args ) {
        Scanner sc = new Scanner(System.in) ;
        BankAccount bank01 = new BankAccount("VN-1000706499","Nguyễn Trần Gia Hân", BigDecimal.valueOf(5000.00), true) ;
        BankAccount bank02 = new BankAccount("VN-201104264" , "Đặng Hoàng Giang",BigDecimal.valueOf(2000.00) , true ) ;
//        BankAccount bank03 = new BankAccount("VN-102006789" , "Nguyên Thị Cẩm Kiều" , BigDecimal.valueOf(7000.00) , true) ;
        BankService service = new BankService() ;
        while (true) {
            System.out.println("0.Thoát chương trình");
            System.out.println("1.Xem số dư của tài khoản");
            System.out.println("2.Nạp tiền ");
            System.out.println("3.Rút tiền ");
            System.out.println("4.Quản lí tài khoản ngân hàng ");
            System.out.println("5.Khóa tài khoản ngân hàng ");
            System.out.println("6.Chuyển tiền ");
            System.out.println("Nhập lựa chọn của bạn !");
            int choice ;
            int n ;
            BigDecimal amount ;
            try {
                    choice= sc.nextInt();
            }catch (NumberFormatException e ) {
                System.out.println("Vui lòng nhập đúng định dạng ");
                continue;
            }
            switch (choice) {
                case 0:
                    System.out.println("Thoát chương trình ! ");
                    sc.close();
                    break;
                case 1:
                    BigDecimal nowAmount ;
                    System.out.println("Xem số dư tài khoản ");
                    System.out.println("Bạn muốn xem số dư của tài khoản nào ? 1.bank01 / 2.bank02");
                    n = sc.nextInt() ;
                    if (n ==1 ) {
                        nowAmount = bank01.getBalance();
                    System.out.println("Số dư hiện tại: "+nowAmount);
                    } else if (n==2 ) {
                        nowAmount = bank02.getBalance();
                        System.out.println("Số dư hiện tại: "+nowAmount);
                    }
                    break;
                case 2:
                    boolean check01 = bank01.lockAccount();
                    if (!check01){
                        System.out.println("Tài khoản đã bị khóa ");
                        break;
                    }
                    System.out.println("Nạp tiền vào tài khoản :");
                    System.out.println("Nhập số tiền bạn cần nạp: ");
                    amount = sc.nextBigDecimal();
                    sc.nextLine();
                    System.out.println("Nhấn '1'.Tiếp tục nếu bạn muốn nạp số tiền  hiện tại\n'2'Nếu bạn muốn hoàn tác thủ tục ");
                    n = sc.nextInt();
                    bank01.deposit(n , amount);
                    break;
                case 3:
                    boolean check = bank01.lockAccount();
                    if (!check){
                        System.out.println("Tài khoản đã bị khóa ");
                        break;
                    }
                    System.out.println("Rút tiền trong tài khoản  :");
                    System.out.println("Nhập số tiền bạn cần rút: ");
                    BigDecimal money = sc.nextBigDecimal();
                    sc.nextLine();
                    System.out.println("Nhấn '1'.Tiếp tục nếu bạn muốn nạp số tiền  hiện tại\n'2'Nếu bạn muốn hoàn tác thủ tục ");
                    int choose = sc.nextInt();
                    bank01.withdraw(choose , money);
                    break;
                case 4:
                    System.out.println("Tài khoản ngân hàng :");
                    bank01.displayInfor();
                    break ;
                case 5:
                    System.out.println("Thực hiện khóa tài khoản ngân hàng");
                    boolean isActive = bank01.lockAccount();
                    if (!isActive){
                        System.out.println("Đã khóa tài khoản thành công  :"+isActive);
                    }
                    break;
                case 6:
                    System.out.println("Chọn tài khoản nguồn");
                    int m = sc.nextInt();
                    if ( m==1 ) {
                        System.out.println("Mã tài khoản: "+bank01.getAccountNumber() +" ----------->"+bank02.getAccountNumber());
                        System.out.println("Nhập số tiền mà bạn cần giao dịch , yêu cầu số tiền > 0   ");
                        amount = sc.nextBigDecimal() ;
                        sc.nextLine() ;
                        service.checkThisOne(bank01 , bank02 , amount );
                        System.out.println("Nhấn '1'.Tiếp tục nếu bạn muốn nạp số tiền  hiện tại\n'2'Nếu bạn muốn hoàn tác thủ tục ");
                        n = sc.nextInt();
                        sc.nextLine() ;
                        service.transfer(n , bank01 , bank02 , amount );
                    } else if (m==2) {
                        System.out.println("Mã tài khoản: "+bank02.getAccountNumber() +" ----------->"+bank01.getAccountNumber());
                        System.out.println("Nhập số tiền mà bạn cần giao dịch , yêu cầu số tiền > 0   ");
                        amount = sc.nextBigDecimal() ;
                        sc.nextLine() ;
                        service.checkThisOne(bank02 , bank01 , amount  );
                        System.out.println("Nhấn '1'.Tiếp tục nếu bạn muốn nạp số tiền  hiện tại\n'2'Nếu bạn muốn hoàn tác thủ tục ");
                        n = sc.nextInt();
                        sc.nextLine() ;
                        service.transfer(n ,  bank02 , bank01 , amount );
                    }
            }
        }
    }
}
