
package Lec6_loops;

import java.util.Scanner;
public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int so;
        int tong = 0;
        int dem = 0;
        System.out.println("Nhap cac so nguyen: ");       
        while (true) {
            System.out.print("Nhap so: ");
            so = sc.nextInt();          
            if (so == 0) {
                break;
            }         
            tong += so;
            dem++;
        }      
        if (dem == 0) {
            System.out.println("khong the tinh trung binh");
        } else {
            double trungBinh = (double) tong / dem;
            System.out.println("Trung binh cong = " + trungBinh);
        }
    }
}
