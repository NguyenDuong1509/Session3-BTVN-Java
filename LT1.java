import java.util.Scanner;

public class LT1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên khách hàng:");
        String tenKH = sc.nextLine();
        System.out.println("Nhập tên sản phẩm:");
        String tenSP = sc.nextLine();
        System.out.println("Nhập giá sản phẩm:");
        float giaSP = sc.nextFloat();
        System.out.println("Số lượng mua là:");
        int soLuong = sc.nextInt();
        System.out.println("Khách có thẻ thành viên không:");
        boolean theTV = sc.nextBoolean();

        System.out.println("Thành tền là:");
        float thanhTien = 0;
        thanhTien = giaSP * soLuong;
        float tongTien = 0;
        float giamGia =0;
        if (theTV) {
            System.out.println("Có thẻ thành viên nên tổng tiền là:");
            giamGia = thanhTien * 0.1f;
        }
        float tienSauGiam = thanhTien - giamGia;
        float VAT = tienSauGiam * 0.8f;
        tongTien = tienSauGiam + VAT;

        System.out.println("Khách hàng:"+tenKH);
        System.out.println("Sản phẩm:"+tenSP);
        System.out.println("Giá:"+giaSP);
        System.out.println("Số lượng:"+soLuong);
        System.out.println("Thành tiền:"+thanhTien);
        System.out.println("Giảm giá:"+giamGia);
        System.out.println("Tiền VAT:"+VAT);
        System.out.println("Tổng tiền thanh toán:"+tongTien);

    }
}
