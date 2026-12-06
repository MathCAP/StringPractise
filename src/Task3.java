import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите почту:");
        String email = sc.nextLine();

        if (email.endsWith("@university.edu")) {
            System.out.println("Это почта университета");
        } else {
            System.out.println("Это не почта университета");
        }
    }
}