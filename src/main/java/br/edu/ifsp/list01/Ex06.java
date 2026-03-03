package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex06 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final double l = scanner.nextDouble();
        final double a = scanner.nextDouble();
        final double c = scanner.nextDouble();
        final double m = scanner.nextDouble();
        final Ex06 ex06 = new Ex06();
        System.out.println(ex06.compute(l, a, c, m));
    }

    String compute(double L, double a, double c, double m) {
        double area = L * a;
        int latas = (int) Math.ceil(area / m);
        double custo = latas * c;
        return latas + " " + String.format("%.2f", custo);
    }
}
