import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите имя:");
        String firstName = sc.nextLine();
        System.out.println("Введите фамилию:");
        String lastName = sc.nextLine();

        System.out.println(firstName.charAt(0) + "." + lastName.charAt(0) + ".");
    }
}