package tasks;

import java.util.Scanner;

public class Task2_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите строку a: ");
        String a = sc.nextLine();

        System.out.print("Введите строку b: ");
        String b = sc.nextLine();

        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        sc.close();
    }
}
