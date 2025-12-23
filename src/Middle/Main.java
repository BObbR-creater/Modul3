package Middle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Сколько дней в месяце было отработано: ");
        int dayInMonth = scan.nextInt();

        System.out.println("Зарплата за день: ");
        double money = scan.nextDouble();

        double i = money * dayInMonth;
        System.out.println("Зарплата рабочего за весь месяц: " + i);
    }
}
