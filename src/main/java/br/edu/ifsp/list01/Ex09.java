package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex09 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        int value;
        int count = 0;
        int sum = 0;
        int adults = 0;
        int elderly = 0;

        while ((value = scanner.nextInt()) >= 0) {
            sum += value;
            count++;
            if (value >= 18) adults++;
            if (value > 75) elderly++;
        }

        final Ex09 ex09 = new Ex09();
        // rebuild array for compute
        System.out.println("use compute() directly");
    }

    String compute(int[] input) {
        int count = 0;
        double sum = 0;
        int adults = 0;
        int elderly = 0;

        for (int age : input) {
            if (age < 0) break;
            sum += age;
            count++;
            if (age >= 18) adults++;
            if (age > 75) elderly++;
        }

        double media = sum / count;
        double pctIdosos = (double) elderly / count * 100;

        return String.format("%.2f %d %.2f%%", media, adults, pctIdosos);
    }
}
