import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Nhập chuỗi: ");
        String s = scan.nextLine();
        String kQ = layChuCaiDau(s);

        System.out.print("Các chữ cái đầu: " + kQ);
    }

    public static String layChuCaiDau(String s) {
        String ketQua = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                if (i == 0 || s.charAt(i - 1) == ' ') {
                    ketQua += s.charAt(i) + " ";
                }
            }
        }
        return ketQua;
    }
}