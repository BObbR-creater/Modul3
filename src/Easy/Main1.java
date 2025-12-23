package Easy;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите 3 вещественных числа: ");

        double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();

        double s = a + b + c;
        System.out.println("Сумма этих чисел: " + s);

        double j = a * b * c;
        System.out.println("Произведение этих чисел: " + j);
    }
}
