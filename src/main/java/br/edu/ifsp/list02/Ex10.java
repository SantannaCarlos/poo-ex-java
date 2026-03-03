package br.edu.ifsp.list02;

import java.util.Scanner;

public class Ex10 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int x = scanner.nextInt();
        final int y = scanner.nextInt();
        final int a = scanner.nextInt();
        final int f = scanner.nextInt();
        final int d = scanner.nextInt();
        final Ex10 ex10 = new Ex10();
        System.out.println(ex10.compute(x, y, a, f, d));
    }

    String compute(int x, int y, int a, int f, int d) {
        if (d < 0 || f < 0 || f > 180) return "Erro";

        // Ângulo do feixe no referencial do mundo
        // a é a orientação do robô; feixe relativo ao front = (f - 90)
        // Mas o feixe vai para a direita positivo, ajuste: total = a - (f - 90)
        double totalDegrees = a - (f - 90.0);
        double totalRadians = Math.toRadians(totalDegrees);

        int x2 = (int) Math.round(x + d * Math.cos(totalRadians));
        int y2 = (int) Math.round(y + d * Math.sin(totalRadians));

        return "(" + x2 + "," + y2 + ")";
    }
}
