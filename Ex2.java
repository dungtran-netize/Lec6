
package Lec6_loops;
import java.util.Scanner;
public class Ex2 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("nhap bang cuu chuong: ");
        int x = sc.nextInt();
        int tich = 1;
        for(int i = 1; i <= 10; i++){
            tich = i*x;
            System.out.println(x + " x " + i + " = " + tich);
            
        }
        
    }
}
