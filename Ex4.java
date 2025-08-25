
package Lec6_loops;

import java.util.Scanner;
public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.print("Nhap chieu cao h: ");
        int h = sc.nextInt();
        System.out.println("Tam giac vuong:");
        for (int i = 1; i <= h; i++) { 
            for (int j = 1; j <= i; j++) { 
                System.out.print(j + " ");
            }
            System.out.println(); 
        }
    }
}
