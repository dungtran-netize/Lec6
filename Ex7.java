
package Lec6_loops;
import java.util.Scanner;
import java.util.Random;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int soBiMat = rand.nextInt(100) + 1;
        int doan;
        while (true) {
            System.out.print("Nhap so ban doan: ");
            doan = sc.nextInt();

              if (doan < soBiMat) {
                System.out.println("So cua ban nho hon so bi mat");
            } else if (doan > soBiMat) {
                System.out.println("So cua ban lon hon so bi mat");
            } else {
                System.out.println("Chuc mung ban da doan dung");
                break;
            }
        }
    }
}
