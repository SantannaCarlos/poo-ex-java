package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex10 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int x1 = scanner.nextInt();
        final int v1 = scanner.nextInt();
        final int x2 = scanner.nextInt();
        final int v2 = scanner.nextInt();
        final Ex10 ex10 = new Ex10();
        System.out.println(ex10.compute(x1, v1, x2, v2));
    }

    String compute(int x1, int v1, int x2, int v2) {
        if (v1 == v2) {
            return x1 == x2 ? "SIM" : "NAO";
        }

        int diff = x2 - x1;
        int velDiff = v1 - v2;

        if (diff % velDiff != 0) return "NAO";

        int t = diff / velDiff;
        return t >= 0 ? "SIM" : "NAO";
    }
}
