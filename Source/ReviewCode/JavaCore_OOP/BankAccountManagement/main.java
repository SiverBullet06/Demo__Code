package JavaCore_OOP.BankAccountManagement;

import java.math.BigDecimal;
import java.util.Scanner;

public class main {
    public static void main ( String [] args ) {
        Scanner sc = new Scanner(System.in) ;
        BankAccount bank01 = new BankAccount("VN-1000706499","Nguyễn Trần Gia Hân", BigDecimal.valueOf(5000.00), true) ;
        while (true) {
            System.out.println("0.Thoát chương trình");
            System.out.println("1.Xem số dư của tài khoản");
            System.out.println("2.Nạp tiền ");
            System.out.println("3.Rút tiền ");
            System.out.println("4.Quản lí tài khoản ngân hàng ");
            System.out.println("5.Khóa tài khoản ngân hàng ");
            System.out.println("Nhập lựa chọn của bạn !");
            int choice ;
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
                    System.out.println("Xem số dư tài khoản ");
                    BigDecimal nowAmount = bank01.getBalance() ;
                    System.out.println("Số dư hiện tại: "+nowAmount);
                    break;
                case 2:
                    boolean check01 = bank01.lockAccount();
                    if (!check01){
                        System.out.println("Tài khoản đã bị khóa ");
                        break;
                    }
                    System.out.println("Nạp tiền vào tài khoản :");
                    System.out.println("Nhập số tiền bạn cần nạp: ");
                    BigDecimal amount = sc.nextBigDecimal();
                    sc.nextLine();
                    System.out.println("Nhấn '1'.Tiếp tục nếu bạn muốn nạp số tiền  hiện tại\n'2'Nếu bạn muốn hoàn tác thủ tục ");
                    int n = sc.nextInt();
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
            }
        }
    }
}
