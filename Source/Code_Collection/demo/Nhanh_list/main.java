package Nhanh_list;

import java.util.Scanner;

public class main {
    public static void main ( String []args ){
        Scanner sc = new Scanner(System.in);
        index_list indexList = new index_list();
        indexList.init_Data();
        while (true ) {
            System.out.println("0.Thoát chương trình !");
            System.out.println("1.Nhập số lượng sinh viên muốn thêm :");
            System.out.println("2.Xuất danh sách sinh viên :");
            System.out.println("3.Tìm địa chỉ của sinh viên trong danh sách");
            System.out.println("4.Thêm sinh viên vào đầu danh sách");
            System.out.print("Nhập yêu cầu mà bạn muốn thực hiện :");
            int choose = sc.nextInt() ;
            sc.nextLine() ;
            switch (choose) {
                case 0:
                    System.out.println("0.Thoát chương trình !");
                    sc.close();
                    break;
                case 1:
                    System.out.println("1.Nhập số lượng sinh viên muốn thêm :");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for ( int i =0;i< n;i++ ){
                        indexList.inputStudent(sc);
                        indexList.addStudent(sc);
                    }
                    break;
                case 2:
                    System.out.println("2.Xuất danh sách sinh viên :");
                    indexList.display();
                    break;
                case 3:
                    System.out.println("3.Tìm địa chỉ của sinh viên trong danh sách");
                    String key = sc.nextLine();
                    boolean check = indexList.getStudentIndex(key) ;
                    if (!check){
                        System.out.println("Không tồn tại sinh viên !");
                    }
                    break ;
                case 4:
                    System.out.println("Thêm sinh viên vào đầu danh sách");
                    indexList.addFirst(sc);
            }
        }
    }
}
