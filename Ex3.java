
package Lec6_loops;
import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu cao: ");
        int chieuCao = sc.nextInt();

        System.out.print("Nhap chieu rong: ");
        int chieuRong = sc.nextInt();

       
        System.out.println("Hinh chu nhat: ");
        for (int i = 0; i < chieuCao; i++) {  
            for (int j = 0; j < chieuRong; j++) {  
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
