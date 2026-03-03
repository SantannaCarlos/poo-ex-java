package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex04 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int n = scanner.nextInt();
        final int c = scanner.nextInt();
        final int m = scanner.nextInt();
        final Ex04 ex04 = new Ex04();
        System.out.println(ex04.compute(n, c, m));
    }

    int compute(int n, int c, int m) {
        int chocolates = n / c;
        int wrappers = chocolates;

        while (wrappers >= m) {
            int gained = wrappers / m;
            wrappers = wrappers % m + gained;
            chocolates += gained;
        }

        return chocolates;
    }
}
