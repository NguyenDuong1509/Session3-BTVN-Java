import java.util.Scanner;

public class LT3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soNhanVien = 0;
        double tongLuong = 0;
        double maxLuong = Double.MIN_VALUE;
        double minLuong = Double.MAX_VALUE;
        double tongThuong = 0;

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    while (true) {
                        System.out.print("Nhập lương (-1 để kết thúc): ");
                        double luong = sc.nextDouble();

                        if (luong == -1) break;

                        if (luong < 0 || luong > 500) {
                            System.out.println("❌ Lương không hợp lệ! (0 - 500 triệu)");
                            continue;
                        }
                        if (luong < 5) {
                            System.out.println("Thu nhập thấp");
                        } else if (luong < 15) {
                            System.out.println("Thu nhập trung bình");
                        } else if (luong < 50) {
                            System.out.println("Thu nhập khá");
                        } else {
                            System.out.println("Thu nhập cao");
                        }
                        double thuong = 0;
                        if (luong <= 5) {
                            thuong = luong * 0.05;
                        } else if (luong <= 15) {
                            thuong = luong * 0.10;
                        } else if (luong <= 50) {
                            thuong = luong * 0.15;
                        } else if (luong <= 100) {
                            thuong = luong * 0.20;
                        } else {
                            thuong = luong * 0.25;
                        }
                        tongThuong += thuong;
                        soNhanVien++;
                        tongLuong += luong;

                        if (luong > maxLuong) maxLuong = luong;
                        if (luong < minLuong) minLuong = luong;
                    }
                    break;

                case 2:
                    if (soNhanVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.println("\n===== THỐNG KÊ =====");
                        System.out.println("Số nhân viên: " + soNhanVien);
                        System.out.println("Lương trung bình: " + (tongLuong / soNhanVien) + " triệu");
                        System.out.println("Lương cao nhất: " + maxLuong + " triệu");
                        System.out.println("Lương thấp nhất: " + minLuong + " triệu");
                        System.out.println("Tổng tiền lương: " + tongLuong + " triệu");
                    }
                    break;

                case 3:
                    if (soNhanVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.println("Tổng tiền thưởng cho nhân viên: " + tongThuong + " triệu");
                    }
                    break;

                case 4:
                    System.out.println("Kết thúc chương trình!");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
