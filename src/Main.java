public class Main {
    public static void main(String[] args) {

        // Задача 1
        System.out.println("=== Задача 1 ===");
        int[] weeklyExpenses = {15000, 22000, 18500, 21000, 19500}; // Примерные значения
        int totalExpenses = 0;
        for (int i = 0; i < weeklyExpenses.length; i++) {
            totalExpenses += weeklyExpenses[i];
        }
        System.out.println("Сумма трат за месяц составила " + totalExpenses + " рублей");
        System.out.println();

        // Задача 2
        System.out.println("=== Задача 2 ===");
        // Массив weeklyExpenses уже заполнен из задачи 1
        int minExpense = weeklyExpenses[0];
        int maxExpense = weeklyExpenses[0];

        for (int i = 1; i < weeklyExpenses.length; i++) {
            if (weeklyExpenses[i] < minExpense) {
                minExpense = weeklyExpenses[i];
            }
            if (weeklyExpenses[i] > maxExpense) {
                maxExpense = weeklyExpenses[i];
            }
        }
        System.out.println("Минимальная сумма трат за неделю составила " + minExpense + " рублей. Максимальная сумма трат за неделю составила " + maxExpense + " рублей");
        System.out.println();

        // Задача 3
        System.out.println("=== Задача 3 ===");
        // Массив weeklyExpenses уже заполнен из задачи 1
        double averageExpense = (double) totalExpenses / weeklyExpenses.length;
        System.out.println("Средняя сумма трат за месяц составила " + averageExpense + " рублей");
        System.out.println();

        // Задача 4
        System.out.println("=== Задача 4 ===");
        char[] reverseFullName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};

        int length = reverseFullName.length;
        for (int i = 0; i < length / 2; i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[length - 1 - i];
            reverseFullName[length - 1 - i] = temp;
        }

        for (int i = 0; i < reverseFullName.length; i++) {
            System.out.print(reverseFullName[i]);
        }
        System.out.println();
    }
}