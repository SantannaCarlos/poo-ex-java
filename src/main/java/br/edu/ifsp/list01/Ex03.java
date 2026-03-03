package br.edu.ifsp.list01;

import java.util.Scanner;

public class Ex03 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int input = scanner.nextInt();
        final Ex03 ex03 = new Ex03();
        System.out.println(ex03.compute(input));
    }

    String compute(int input) {
        if (input <= 0) return "Erro";

        if (input % 400 == 0) return "Ano bissexto";
        if (input % 4 == 0 && input % 100 != 0) return "Ano bissexto";

        return "Ano nao bissexto";
    }
}
