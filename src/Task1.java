import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scannerInput(scanner, "a");
        int b = scannerInput(scanner, "b");

        scanner.close();

        if (a == b) {
            System.out.printf("a = b (%d = %d)\n", a, b);
        } else if (a > b) {
            System.out.printf("a > b (%d > %d)\n", a, b);
        } else {
            System.out.printf("a < b (%d < %d)\n", a, b);
        }

        String strB = (b >= 0) ? String.valueOf(b) : "(" + String.valueOf(b) + ")";

        System.out.println(a + " + " + strB + " = " + (a + b));
        System.out.println(a + " - " + strB + " = " + (a - b));
        System.out.println(a + " * " + strB + " = " + (a * b));
        if (b != 0) {
            double result = (double) a / b;
            System.out.println(a + " / " + strB + " = " + result);
        } else {
            System.out.println("Деление не выполнено: делить на ноль нельзя!");
        }

    }

    static int scannerInput(Scanner myScanner, String valueName) {

        int value;

        while (true) {
            System.out.print("Введите целое число " + valueName + ": ");
            String input = myScanner.nextLine().trim(); // Считываем строку и убираем пробелы по краям

            if (isValidInteger(input)) {
                value = Integer.parseInt(input);
                break; // Корректное число введено, выходим из цикла
            } else {
                System.out.println("Ошибка: введённое значение не является целым числом. Попробуйте ещё раз.");
            }
        }

        return value;
    }

    // Метод для проверки, является ли строка чистым целым числом
    private static boolean isValidInteger(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        // Проверяем, содержит ли строка пробелы
        if (str.contains(" ")) {
            return false;
        }

        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}