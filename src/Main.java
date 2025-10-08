public class Main {
    public static void main(String[] args) {

        int targetAmount = 2459000;
        int monthlySave = 15000;
        int totalSaved = 0;
        int monthCount = 0;

        while (totalSaved < targetAmount) {
            monthCount++;
            totalSaved += monthlySave;
            System.out.println("Месяц " + monthCount + ", сумма накоплений равна " + totalSaved + " рублей");
        }

        System.out.println("=======");

        int forward = 1;
        while (forward <= 10) {
            System.out.print(forward + " ");
            forward++;
        }
        System.out.println();

        for (int backward = 10; backward >= 1; backward--) {
            System.out.print(backward + " ");
        }
        System.out.println();

        int population = 12000000;
        double birthRate = 17.0 / 1000;
        double deathRate = 8.0 / 1000;
        double netGrowth = birthRate - deathRate;

        for (int year = 1; year <= 10; year++) {
            population += (int) (population * netGrowth);
            System.out.println("Год " + year + ", численность населения составляет " + population);
        }

        System.out.println("======");

        double vasiliyMoney = 15000;
        double vasiliyTarget = 12000000;
        double interest = 0.07;
        int vasiliyMonth = 0;

        while (vasiliyMoney < vasiliyTarget) {
            vasiliyMonth++;
            vasiliyMoney += vasiliyMoney * interest;
            System.out.println("Месяц " + vasiliyMonth + ", сумма накоплений: " + vasiliyMoney);
        }

        System.out.println("========");

        double vasiliySixth = 15000;
        int sixthMonth = 0;

        while (vasiliySixth < vasiliyTarget) {
            sixthMonth++;
            vasiliySixth += vasiliySixth * interest;
            if (sixthMonth % 6 == 0) {
                System.out.println("Месяц " + sixthMonth + ", накопления: " + vasiliySixth);
            }
        }

        System.out.println("======");

        double vasiliyHalfYear = 15000;
        int halfYearCounter = 0;

        for (int i = 1; i <= 9 * 12; i++) {
            vasiliyHalfYear += vasiliyHalfYear * interest;
            if (i % 6 == 0) {
                halfYearCounter++;
                System.out.println("Через " + halfYearCounter + " полгода: " + vasiliyHalfYear);
            }
        }

        System.out.println("======");

        int firstFriday = 3;
        int day = firstFriday;

        while (day <= 31) {
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            day += 7;
        }

        System.out.println("=====");

        int startYear = 2024 - 200;
        int endYear = 2024 + 100;
        int cometPeriod = 79;

        for (int year = startYear; year <= endYear; year++) {
            if (year % cometPeriod == 0) {
                System.out.println(year);
            }
        }
    }
}
