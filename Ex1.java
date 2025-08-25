
package Lec6_loops;

import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tong = 0;
        int n = sc.nextInt();
        for(int i = 0; i <= n; i++){
            tong += i;
        }
        System.out.println(tong);
    }
}
