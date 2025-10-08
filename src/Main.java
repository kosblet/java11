public class Main {
    public static void main(String[] args) {
        int myNumber = 44;
        byte smallValue =10;
        short mediumValue =303;
        long bigValue = 1000000;
        float decimalFloat = 3.75f;
        double decimalDouble = 2.71828;

        System.out.println("Значение переменной myNumber с типом int равно " + myNumber);
        System.out.println("Значение переменной smallValue с типом byte равно " + smallValue);
        System.out.println("Значение переменной mediumValue с типом short равно " + mediumValue);
        System.out.println("Значение переменной bigValue с типом long равно " + bigValue);
        System.out.println("Значение переменной decimalFloat с типом float равно " + decimalFloat);
        System.out.println("Значение переменной decimalDouble с типом double равно " + decimalDouble);

        System.out.println("========");


        double value1 = 27.12;
        long value2 = 987678965549L;
        double value3 = 2.786;
        int value4 = 569;
        int value5 = -159;
        int value6 = 27897;
        byte value7 = 67;

        System.out.println(value1);
        System.out.println(value2);
        System.out.println(value3);
        System.out.println(value4);
        System.out.println(value5);
        System.out.println(value6);
        System.out.println(value7);

        System.out.println("==========");


        int studentsLudmila = 23;
        int studentsAnna = 27;
        int studentsEkaterina = 30;
        int totalStudents = studentsLudmila + studentsAnna + studentsEkaterina;
        int totalPaper = 480;
        int paperPerStudent = totalPaper / totalStudents;

        System.out.println("На каждого ученика рассчитано " + paperPerStudent + " листов бумаги");

        System.out.println("========");

        int bottlesPer2Minutes = 16;
        int bottlesPerMinute = bottlesPer2Minutes / 2;

        int bottles20Min = bottlesPerMinute * 20;
        int bottlesPerDay = bottlesPerMinute * 60 * 24;
        int bottles3Days = bottlesPerDay * 3;
        int bottlesMonth = bottlesPerDay * 30;

        System.out.println("За 20 минут машина произвела " + bottles20Min + " штук бутылок");
        System.out.println("За сутки машина произвела " + bottlesPerDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела " + bottles3Days + " штук бутылок");
        System.out.println("За 1 месяц машина произвела " + bottlesMonth + " штук бутылок");

        System.out.println("========");

        int totalPaintCans = 120;
        int whitePerClass = 2;
        int brownPerClass = 4;
        int totalPerClass = whitePerClass + brownPerClass;
        int numberOfClasses = totalPaintCans / totalPerClass;
        int whitePaint = whitePerClass * numberOfClasses;
        int brownPaint = brownPerClass * numberOfClasses;

        System.out.println("В школе, где " + numberOfClasses + " классов, нужно " + whitePaint + " банок белой краски и " + brownPaint + " банок коричневой краски");

        System.out.println("========");

        int bananasCount = 5;
        int bananaWeight = 80;
        int milkMl = 200;
        int milkWeightPer100ml = 105;
        int iceCreamCount = 2;
        int iceCreamWeight = 100;
        int eggsCount = 4;
        int eggWeight = 70;

        int totalGrams = bananasCount * bananaWeight +
                (milkMl / 100) * milkWeightPer100ml +
                iceCreamCount * iceCreamWeight +
                eggsCount * eggWeight;

        double totalKg = totalGrams / 1000.0;

        System.out.println("Вес завтрака: " + totalGrams + " граммов (" + totalKg + " кг)");

        System.out.println("========");

        int weightToLoseKg = 7;
        int gramsToLose = weightToLoseKg * 1000;
        int dailyLossMin = 250;
        int dailyLossMax = 500;

        int daysMin = gramsToLose / dailyLossMin;
        int daysMax = gramsToLose / dailyLossMax;
        int daysAverage = (daysMin + daysMax) / 2;

        System.out.println("При потере 250 г/день: " + daysMin + " дней");
        System.out.println("При потере 500 г/день: " + daysMax + " дней");
        System.out.println("В среднем: " + daysAverage + " дней");

        System.out.println("========");

        int mashaSalary = 67760;
        int denisSalary = 83690;
        int kristinaSalary = 76230;

        int mashaNewSalary = mashaSalary + (mashaSalary * 10 / 100);
        int denisNewSalary = denisSalary + (denisSalary * 10 / 100);
        int kristinaNewSalary = kristinaSalary + (kristinaSalary * 10 / 100);

        int mashaYearlyDiff = (mashaNewSalary - mashaSalary) * 12;
        int denisYearlyDiff = (denisNewSalary - denisSalary) * 12;
        int kristinaYearlyDiff = (kristinaNewSalary - kristinaSalary) * 12;

        System.out.println("Маша теперь получает " + mashaNewSalary + " рублей. Годовой доход вырос на " + mashaYearlyDiff + " рублей.");
        System.out.println("Денис теперь получает " + denisNewSalary + " рублей. Годовой доход вырос на " + denisYearlyDiff + " рублей.");
        System.out.println("Кристина теперь получает " + kristinaNewSalary + " рублей. Годовой доход вырос на " + kristinaYearlyDiff + " рублей.");


    }

}
