import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Nhập số nguyên dương n: ");
        int n = Integer.parseInt(scan.nextLine());
        int tong=tongSoChan(n);
        System.out.print("Tổng tất cả các số chẵn từ 0 đến "+n+": "+tong);
    }
    public static int tongSoChan (int n) {
        int sum = 0;
        for (int i = 0; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }
}