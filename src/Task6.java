import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите слово:");
        String word = sc.nextLine();

        if (word.length() >= 4) {
            String first = word.substring(0, 3);
            String last = word.substring(word.length() - 2);
            System.out.println(first + last);
        } else {
            System.out.println("Слово слишком короткое");
        }
    }
}