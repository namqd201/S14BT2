import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class XuLyDanhSachChuoi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> soHopLe = new ArrayList<>();
        int demKhongHopLe = 0;

        System.out.println("Nhap cac chuoi (nhap 'exit' de ket thuc):");

        while (true) {
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int number = Integer.parseInt(input);
                soHopLe.add(number);
            } catch (NumberFormatException e) {
                demKhongHopLe++;
            }
        }

        // Thong ke va hien thi ket qua
        System.out.println("So luong chuoi hop le: " + soHopLe.size());
        System.out.println("So luong chuoi khong hop le: " + demKhongHopLe);
        System.out.println("Danh sach so nguyen chuyen doi thanh cong:");

        for (int n : soHopLe) {
            System.out.print(n + " ");
        }

        scanner.close();
    }
}
