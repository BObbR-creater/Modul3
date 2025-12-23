package Middle;

import java.util.Scanner;

public class Main3 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Напиши строку, а я посчитаю её длину ");
        String a = scan.nextLine();

        System.out.println("Длина вашей строки - " + a.length());
    }
}
