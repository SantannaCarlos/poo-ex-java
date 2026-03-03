package br.edu.ifsp.list02;

import java.util.Scanner;

public class Ex07 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int x = scanner.nextInt();
        final int y = scanner.nextInt();
        final int l1 = scanner.nextInt();
        final int h1 = scanner.nextInt();
        final int l2 = scanner.nextInt();
        final int h2 = scanner.nextInt();
        final Ex07 ex07 = new Ex07();
        System.out.println(ex07.compute(x, y, l1, h1, l2, h2));
    }

    String compute(int x, int y, int l1, int h1, int l2, int h2) {
        // Tenta todas as orientações (foto pode ser rotacionada)
        int[][] orientations1 = {{l1, h1}, {h1, l1}};
        int[][] orientations2 = {{l2, h2}, {h2, l2}};

        for (int[] o1 : orientations1) {
            for (int[] o2 : orientations2) {
                // lado a lado horizontalmente
                if (o1[0] + o2[0] <= x && Math.max(o1[1], o2[1]) <= y) return "S";
                // empilhadas verticalmente
                if (Math.max(o1[0], o2[0]) <= x && o1[1] + o2[1] <= y) return "S";
            }
        }

        return "N";
    }
}
