import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.print("Nhập chuỗi: ");
            String s = scan.nextLine();
            boolean ketQua = kiemTraDoiXung(s);
            System.out.println("Kết quả: " + ketQua);
        }
        public static boolean kiemTraDoiXung(String s) {
            for (int i = 0; i < s.length() / 2; i++) {
                if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                    return false;
                }
            }
            return true;
        }
}