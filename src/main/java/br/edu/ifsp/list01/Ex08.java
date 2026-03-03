package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex08 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int n = scanner.nextInt();
        final int c = scanner.nextInt();
        final Ex08 ex08 = new Ex08();
        System.out.println(ex08.compute(n, c));
    }

    int compute(int n, int c) {
        if (n <= c) {
            // Sum: c + (c-1) + ... + (c-n+1)
            return n * c - n * (n - 1) / 2;
        } else {
            // Sum: c + (c-1) + ... + 1 + 1*(n-c)
            return c * (c + 1) / 2 + (n - c);
        }
    }
}
