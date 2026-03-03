package br.edu.ifsp.list02;

import java.util.Scanner;

public class Ex09 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int a = scanner.nextInt();
        final int b = scanner.nextInt();
        final int c = scanner.nextInt();
        final int h = scanner.nextInt();
        final int l = scanner.nextInt();
        final Ex09 ex09 = new Ex09();
        System.out.println(ex09.compute(a, b, c, h, l));
    }

    String compute(int a, int b, int c, int h, int l) {
        // As três faces da caixa são: a×b, a×c, b×c
        int[][] faces = {{a, b}, {a, c}, {b, c}};

        for (int[] face : faces) {
            int f1 = face[0];
            int f2 = face[1];
            // A face pode ser orientada de duas formas
            if ((f1 <= h && f2 <= l) || (f1 <= l && f2 <= h)) return "S";
        }

        return "N";
    }
}
