import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите логин:");
        String username = sc.nextLine();

        if (username.length() >= 5 && !username.contains(" ")) {
            System.out.println("Логин подходит");
        } else {
            System.out.println("Логин не подходит");
        }
    }
}