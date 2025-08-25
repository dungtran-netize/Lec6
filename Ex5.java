
package Lec6_loops;

import java.util.Scanner;
public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nguyen khong am N: ");
        int N = sc.nextInt();
        if (N < 0) {
            System.out.println("Vui long nhap so nguyen khong am");
        } else {
            long giaiThua = 1;
            for (int i = 1; i <= N; i++) {
                giaiThua *= i;
            }
            System.out.println(N + "! = " + giaiThua);
        }
    }
}
