
package Lec6_loops;
import java.util.Scanner;

public class Ex6 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nguyen duong: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("nhap so nguyen duong");
        } else {
            int tong = 0;
            while (n > 0) {
                int chuSo = n % 10; 
                tong += chuSo;      
                n /= 10;            
            }
            System.out.println("Tong = " + tong);
        }
    }
}
