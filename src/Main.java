public class Main { public static void main(String[] args) {
        int targetAmount = 2459000;
        int monthlyContribution = 15000;
        int totalSavings = 0;
        int monthCount = 0;

        while (totalSavings < targetAmount) {
            monthCount++;
            totalSavings += monthlyContribution;
            System.out.println("Месяц " + monthCount + ", сумма накоплений равна " + totalSavings + " рублей");
        }

        System.out.println();

        int number = 1;
        while (number <= 10) {
            System.out.print(number + " ");
            number++;
        }
        System.out.println();

        for (int reverseNumber = 10; reverseNumber >= 1; reverseNumber--) {
            System.out.print(reverseNumber + " ");
        }
        System.out.println();

        int population = 12000000;
        double birthRate = 17.0 / 1000;
        double deathRate = 8.0 / 1000;
        double netGrowthRate = birthRate - deathRate;


        for (int year = 1; year <= 10; year++) {
            population += (int) (population * netGrowthRate);
            System.out.println("Год " + year + ", численность населения составляет " + population);
        }

        System.out.println();

        double vasiliySavings = 15000;
        double vasiliyTarget = 12000000;
        double monthlyInterest = 0.07;
        int vasiliyMonth = 0;

        while (vasiliySavings < vasiliyTarget) {
            vasiliyMonth++;
            vasiliySavings += vasiliySavings * monthlyInterest;
            System.out.println("Месяц " + vasiliyMonth + ", сумма накоплений: " + vasiliySavings);
        }

        System.out.println();

        double vasiliySixthSavings = 15000;
        int sixthMonthCounter = 0;

        while (vasiliySixthSavings < vasiliyTarget) {
            sixthMonthCounter++;
            vasiliySixthSavings += vasiliySixthSavings * monthlyInterest;
            if (sixthMonthCounter % 6 == 0) {
                System.out.println("Месяц " + sixthMonthCounter + ", накопления: " + vasiliySixthSavings);
            }
        }

        System.out.println( );

        double vasiliyHalfYearSavings = 15000;
        int halfYearCount = 0;

        for (int month = 1; month <= 108; month++) {
            vasiliyHalfYearSavings += vasiliyHalfYearSavings * monthlyInterest;
            if (month % 6 == 0) {
                halfYearCount++;
                System.out.println("Через " + halfYearCount + " полгода: " + vasiliyHalfYearSavings);
            }
        }


        System.out.println();

        int firstFriday = 5;
        int currentDay = firstFriday;

        while (currentDay <= 31) {
            System.out.println("Сегодня пятница, " + currentDay + "-е число. Необходимо подготовить отчет");
            currentDay += 7;
        }

        System.out.println();


        int currentYear = 2024;
        int startYear = currentYear - 200;
        int endYear = currentYear + 100;
        int cometPeriod = 79;

        for (int year = startYear; year <= endYear; year++) {
            if (year % cometPeriod == 0) {
                System.out.println(year);
            }
        }
    }
}