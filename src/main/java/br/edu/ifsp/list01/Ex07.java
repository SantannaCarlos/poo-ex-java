package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex07 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int x = scanner.nextInt();
        final double v1 = scanner.nextDouble();
        final double v2 = scanner.nextDouble();
        final double a = scanner.nextDouble();
        final Ex07 ex07 = new Ex07();
        System.out.println(ex07.compute(x, v1, v2, a));
    }

    double compute(int x, double v1, double v2, double a) {
        if (a <= x) return a * v1;
        return a * v2;
    }
}
