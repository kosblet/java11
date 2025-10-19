public class Main {
    public static void main(String[] args) {

        // Задание 1
        System.out.println("=== Задание 1 ===");
        int firstFriday = 5;
        int currentDay = firstFriday;

        while (currentDay <= 31) {
            System.out.println("Сегодня пятница, " + currentDay + "-е число. Необходимо подготовить отчет");
            currentDay += 7;
        }
        System.out.println();


        // Задание 2
        System.out.println("=== Задание 2 ===");
        System.out.println("Версия с do-while:");
        int distance = 0;
        int marathonDistance = 42195;

        do {
            System.out.println("Держитесь! Осталось " + (marathonDistance - distance) + " метров");
            distance += 500;
        } while (distance < marathonDistance);

        System.out.println("\nВерсия с for:");
        for (int d = 0; d < marathonDistance; d += 500) {
            System.out.println("Держитесь! Осталось " + (marathonDistance - d) + " метров");
        }
        System.out.println();


        // Задание 3
        System.out.println("=== Задание 3 ===");
        System.out.println("Версия с while:");
        int budget = 1500;
        int day = 1;
        int remainingBudget = budget;

        while (remainingBudget >= 100) {
            if (day % 5 == 0) {
                day++;
                continue;
            }
            remainingBudget -= 100;
            if (remainingBudget >= 0) {
                day++;
            }
        }
        System.out.println("Бюджета хватит на " + (day - 1) + " дней");

        System.out.println("\nВерсия с for:");
        int budget2 = 1500;
        int day2 = 1;
        int remainingBudget2 = budget2;

        for (; remainingBudget2 >= 100; day2++) {
            if (day2 % 5 == 0) {
                continue;
            }
            remainingBudget2 -= 100;
        }
        System.out.println("Бюджета хватит на " + (day2 - 1) + " дней");
        System.out.println();


        // Задание 4
        System.out.println("=== Задание 4 ===");
        int month = 0;
        int total = 0;
        int goal = 12_000_000;
        int monthlyAdd = 15_000;

        while (true) {
            month++;
            total += monthlyAdd;
            if (month % 6 == 0) {
                total += (int) (total * 0.07);
            }
            System.out.println("Месяц " + month + ", сумма накоплений: " + total);
            if (total >= goal) {
                break;
            }
        }
        System.out.println();


        // Задание 5
        System.out.println("=== Задание 5 ===");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        int maxOverheats = 3;

        while (charge < 100 && overheats < maxOverheats) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка приостановлена.");
                minute += 2;
                continue;
            }
            if (overheats >= maxOverheats) {
                break;
            }
            charge += 2;
        }

        if (overheats >= maxOverheats) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
        } else {
            System.out.println("Устройство полностью заряжено.");
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}