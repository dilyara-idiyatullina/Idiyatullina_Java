public class Task3 {
    public static void main(String[] args) {
        int[] arrayInt = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for (int num : arrayInt) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
    }
}
