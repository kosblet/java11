public class Main {
    public static void main(String[] args) {

        // Задача 1
        System.out.println("=== Задача 1 ===");
        int[] inputArray1 = {45000, 52000, 38000, 61000, 49000};
        float[] outputArray1 = new float[4];

        float sum = 0;
        float max = inputArray1[0];
        float min = inputArray1[0];
        for (int value : inputArray1) {
            sum += value;
            if (value > max) {
                max = value;
            }
            if (value < min) {
                min = value;
            }
        }
        float average = sum / inputArray1.length;

        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = average;

        System.out.println("inputArray1: " + java.util.Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + java.util.Arrays.toString(outputArray1));
        System.out.println();

        // Задача 2
        System.out.println("=== Задача 2 ===");
        int[] inputArray2 = {75000, 82000, 68000, 91000, 79000};
        float[] outputArray2 = new float[inputArray2.length];

        int i = 0;
        for (int value : inputArray2) {
            outputArray2[i] = value * 0.13f;
            i++;
        }

        System.out.println("inputArray2: " + java.util.Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + java.util.Arrays.toString(outputArray2));
        System.out.println();

        // Задача 3
        System.out.println("=== Задача 3 ===");
        int[] inputArray3 = {3000, 6500, 4200, 7800, 2100};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        i = 0;
        for (int value : inputArray3) {
            outputArray3[i] = value > 5000;
            i++;
        }

        System.out.println("inputArray3: " + java.util.Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + java.util.Arrays.toString(outputArray3));
        System.out.println();

        // Задача 4
        System.out.println("=== Задача 4 ===");
        int[] inputArray4 = {15000, 22000, -500, 31000, 18000};
        boolean[] outputArray4 = new boolean[1];
        outputArray4[0] = true;

        for (int value : inputArray4) {
            if (value < 0) {
                outputArray4[0] = false;
                break;
            }
        }

        System.out.println("inputArray4: " + java.util.Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + java.util.Arrays.toString(outputArray4));
        System.out.println();

        // Задача 5
        System.out.println("=== Задача 5 ===");
        int[] inputArray5 = {-12000, 35000, 28000, -5000, 41000};
        int[] outputArray5 = new int[1];
        outputArray5[0] = 0;

        for (int value : inputArray5) {
            if (value > 0) {
                outputArray5[0]++;
            }
        }

        System.out.println("inputArray5: " + java.util.Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + java.util.Arrays.toString(outputArray5));
    }
}