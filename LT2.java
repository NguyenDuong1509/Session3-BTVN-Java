import java.sql.SQLOutput;
import java.util.Scanner;

public class LT2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soHV =0;
        int sumDiem = 0;
        double max = Double.MAX_VALUE;
        double min = Double.MIN_VALUE;

        while(true) {
            System.out.println("\n============Menu===========");
            System.out.println("1.Nhập điểm học viên");
            System.out.println("2.Hiển thị thống kê");
            System.out.println("3.Thoát");
            System.out.println("Chọn chức năng:");
            int chon = sc.nextInt();
            switch (chon) {
                case 1:
                    while (true) {
                        System.out.println("Nếu nhập điểm bằng -1 thì thoát:");
                        double diem = sc.nextDouble();
                        if (diem == -1) {
                            break;
                        }
                        if (diem <0 || diem > 10) {
                            System.out.println("Điểm không hợp lệ!");
                            continue;
                        }
                        if (diem <5) {
                            System.out.println("Xếp loại: Yếu");
                        } else if (diem < 7) {
                            System.out.println("Xếp loại: Trung Bình");
                        } else if (diem <8) {
                            System.out.println("Xếp loại: Khá");
                        } else if (diem < 9) {
                            System.out.println("Xếp loại: Giỏi");
                        } else {
                            System.out.println("Xếp loại: Xuất sắc");
                        }
                        soHV ++;
                        sumDiem += diem;
                        if(diem > max) {
                            max = diem;
                        }
                        if (diem < min) {
                            min = diem;
                        }
                    }
                    break;
                case 2:
                    if(soHV == 0) {
                        System.out.println("Chưa có học viên nào!");
                    }else{
                        System.out.println("\n============MENU===========");
                        System.out.println("Số học viên:" + soHV);
                        System.out.println("Điểm trung bình:"+ (sumDiem/soHV));
                        System.out.println("Điểm cao nhất:" +max);
                        System.out.println("Điểm thấp nhất:"+min);
                    }
                    break;
                case 3:
                    System.out.println("Kết thúc chương trình");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không ");
            }
        }
    }
}
