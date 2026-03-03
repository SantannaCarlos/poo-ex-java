package br.edu.ifsp.list02;

import java.util.Scanner;
import java.util.StringJoiner;

public class Ex06 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int n = scanner.nextInt();
        final int[] a = new int[n];
        final int[] b = new int[n];
        for (int i = 0; i < n; i++) a[i] = scanner.nextInt();
        for (int i = 0; i < n; i++) b[i] = scanner.nextInt();
        final Ex06 ex06 = new Ex06();
        System.out.println(ex06.compute(a, b));
    }

    String compute(int[] arrayA, int[] arrayB) {
        StringJoiner sj = new StringJoiner(" ");
        for (int i = 0; i < arrayA.length; i++) {
            sj.add(String.valueOf(arrayA[i]));
            sj.add(String.valueOf(arrayB[i]));
        }
        return sj.toString();
    }
}
