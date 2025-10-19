import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Задача 1
        System.out.println("=== Задача 1 ===");
        int[] numbers = new int[3];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;

        double[] decimals = {1.57, 7.654, 9.986};

        String[] daysOfWeek = {"Понедельник", "Вторник", "Среда", "Четверг", "Пятница"};

        // Задача 2
        System.out.println("=== Задача 2 ===");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < decimals.length; i++) {
            System.out.print(decimals[i]);
            if (i < decimals.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < daysOfWeek.length; i++) {
            System.out.print(daysOfWeek[i]);
            if (i < daysOfWeek.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println();

        // Задача 3
        System.out.println("=== Задача 3 ===");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = decimals.length - 1; i >= 0; i--) {
            System.out.print(decimals[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = daysOfWeek.length - 1; i >= 0; i--) {
            System.out.print(daysOfWeek[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println();

        // Задача 4
        System.out.println("=== Задача 4 ===");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                numbers[i] += 1;
            }
        }

        System.out.println(Arrays.toString(numbers));
    }
}
