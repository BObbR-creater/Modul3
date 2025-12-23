package Middle;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Будем считать дискриминант)");
        System.out.println("Введи значения a, b и c");

        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();

        int dis = (b * b) - 4 * a * c;
        System.out.println("Дискриминант уравнения: " + dis);
    }
}
