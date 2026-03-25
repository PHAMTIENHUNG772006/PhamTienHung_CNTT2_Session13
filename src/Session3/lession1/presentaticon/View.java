package Session3.lession1.presentaticon;

import Session3.lession1.service.PatientController;

import java.util.Scanner;

public class View {
    private Scanner sc = new Scanner(System.in);
    private PatientController controller = new PatientController();

    public void start() {
        while (true) {
            System.out.println("===== BỆNH VIỆN RIKKEI =====");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Thoát");

            int choice = inputInt("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    admit();
                    break;
                case 2:
                    System.out.println("Thoát chương trình");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }

    private void admit() {
        try {
            System.out.print("Nhập tên bệnh nhân: ");
            String name = sc.nextLine();

            int age = inputInt("Nhập tuổi: ");
            int bedId = inputInt("Nhập mã giường: ");
            double money = inputDouble("Nhập số tiền tạm ứng: ");

            controller.admitPatient(name, age, bedId, money);

        } catch (Exception e) {
            System.out.println("Dữ liệu nhập không hợp lệ");
        }
    }

    private int inputInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số");
            }
        }
    }

    private double inputDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số");
            }
        }
    }
}