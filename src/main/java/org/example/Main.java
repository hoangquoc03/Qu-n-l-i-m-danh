package org.example;
import service.AttendanceManager;
import model.Student;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        manager.add(new Student(name));
                        break;

                    case 2:
                        manager.display();
                        System.out.print("Nhập vị trí sửa: ");
                        int u = Integer.parseInt(sc.nextLine());

                        System.out.print("Tên mới: ");
                        String newName = sc.nextLine();

                        manager.update(u, new Student(newName));
                        break;

                    case 3:
                        manager.display();
                        System.out.print("Nhập vị trí xóa: ");
                        int d = Integer.parseInt(sc.nextLine());

                        manager.delete(d);
                        break;

                    case 4:
                        manager.display();
                        break;

                    case 0:
                        System.out.println("Thoát!");
                        return;

                    default:
                        System.out.println(" Sai lựa chọn!");
                }

            } catch (NumberFormatException e) {
                System.out.println(" Lỗi: Nhập số!");
            }
        }
    }
}