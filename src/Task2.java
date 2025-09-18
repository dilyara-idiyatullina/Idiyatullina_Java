import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String stringA, stringB;
        do {
            System.out.print("Введите строку a: ");
            stringA = scanner.nextLine();
        } while (stringA.isEmpty());

        do {
            System.out.print("Введите строку b: ");
            stringB = scanner.nextLine();
        } while (stringB.isEmpty());

        if (stringA.equals(stringB)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }
}
