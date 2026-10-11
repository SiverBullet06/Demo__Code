package Nhanh_list;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class index_list {
    private static List<Student> list = new ArrayList();

    public Student inputStudent(Scanner sc) {
        Student student = new Student();
        System.out.print("Nhập mã số sinh viên :");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập học và tên sinh viên :");
        String name = sc.nextLine();
        System.out.print("Nhập tuổi của sinh viên :");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập địa chỉ thường trú của sinh viên :");
        String address = sc.nextLine();

        student.setId(id);
        student.setName(name);
        student.setAge(age);
        student.setAddress(address);
        return student ;
    }
    public Student addStudent(Scanner sc ) {
        Student st = inputStudent(sc);
        list.add(st) ;
        System.out.println("Đã thêm sinh viên vào danh sách");
        return st ;
    }

    public void init_Data() {
        list.add(new Student(002, "Quốc Huy", 19, "Khánh Hòa "));
        list.add(new Student(003, "Hoàng Dũng", 23, "Cam Lâm"));
        list.add(new Student(005, "Khánh Nhi", 26, "Nghệ An "));

    }

    public void display() {
        System.out.println("Mã số :\t\tHọ tên :\t\t\tTuổi :\t\tĐia chỉ :\t\t");
        for (Student student : list) {
            System.out.printf("%d\t\t\t%s\t\t\t\t%d\t\t\t%s\n", student.getId(), student.getName(), student.getAge(), student.getAddress());
        }
    }

    public boolean getStudentIndex(String findName) {
        String key = findName.trim();
        for (int i = 0; i < list.size(); i++) {
            Student student = list.get(i);
            if (student.getName().equalsIgnoreCase(key)) {
                System.out.println("Phần tử ở vị trí " + i);
                return true;
            }
        }
        return false;
    }
    public void addFirst (Scanner sc) {
        Student student = inputStudent(sc);
        for ( int i = 0;i<list.size();i++) {
            list.add(0,student );
            System.out.println("Sinh viên đã được thêm vào đầu hệ thống");
            break;
        }
    }
}
