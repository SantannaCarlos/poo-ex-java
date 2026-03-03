package br.edu.ifsp.list02;

import java.util.Scanner;

public class Ex04 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int ia = scanner.nextInt();
        final int ib = scanner.nextInt();
        final int fa = scanner.nextInt();
        final int fb = scanner.nextInt();
        final Ex04 ex04 = new Ex04();
        System.out.println(ex04.compute(ia, ib, fa, fb));
    }

    int compute(int ia, int ib, int fa, int fb) {
        // C2 toggles both A and B. C1 toggles only A.
        // Determine how many times to press C2 (0 or 1)
        int pressC2 = (ib != fb) ? 1 : 0;

        // After C2: A becomes ia XOR pressC2
        int aAfterC2 = ia ^ pressC2;

        // C1 needed if aAfterC2 != fa
        int pressC1 = (aAfterC2 != fa) ? 1 : 0;

        return pressC1 + pressC2;
    }
}
