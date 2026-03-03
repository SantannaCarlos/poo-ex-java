package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex02 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int a = scanner.nextInt();
        final int b = scanner.nextInt();
        final int c = scanner.nextInt();
        final Ex02 ex02 = new Ex02();
        System.out.println(ex02.compute(a, b, c));
    }

    String compute(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) return "Erro";

        if (a + b <= c || a + c <= b || b + c <= a) return "Nao forma triangulo";

        if (a == b && b == c) return "Equilatero";
        if (a == b || b == c || a == c) return "Isosceles";

        return "Escaleno";
    }
}
