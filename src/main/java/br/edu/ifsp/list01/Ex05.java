package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex05 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int l = scanner.nextInt();
        final double m = scanner.nextDouble();
        final double a = scanner.nextDouble();
        final int v = scanner.nextInt();
        final Ex05 ex05 = new Ex05();
        System.out.println(ex05.compute(l, m, a, v));
    }

    String compute(int L, double m, double a, int v) {
        if (v <= L) return String.format("%.2f", 0.0);

        double multa = m + a * (v - L);
        return String.format("%.2f", multa);
    }
}
