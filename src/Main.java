public class Main {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        System.out.println();

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println();

        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }

        System.out.println();

        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        System.out.println();

        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " год является високосным");
        }

        System.out.println();

        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }

        System.out.println();

        int num = 1;
        for (int i = 0; i < 10; i++) {
            System.out.println(num);
            num *= 2;
        }

        System.out.println();

        int monthlySave = 29000;
        int total = 0;

        for (int month = 1; month <= 12; month++) {
            total += monthlySave;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println();

        double bankTotal = 0;
        double interest = 0.01;

        for (int month = 1; month <= 12; month++) {
            bankTotal += monthlySave;
            bankTotal += bankTotal * interest;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + bankTotal + " рублей");
        }

        System.out.println();

        for (int i = 1; i <= 10; i++) {
            System.out.println("2*" + i + "=" + (2 * i));
        }
    }
}