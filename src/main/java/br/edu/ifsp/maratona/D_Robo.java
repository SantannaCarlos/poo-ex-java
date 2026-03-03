package br.edu.ifsp.maratona;

import java.util.Scanner;

/*
 * Problema D - Robo (OBI 2013)
 * https://neps.academy/br/exercise/502
 *
 * Grid LxC de 0s e 1s. Ladrilhos pretos (1) formam um caminho unico.
 * Robo começa em (A, B) e segue o caminho ate o fim.
 * Saida: posicao final (linha coluna).
 */
public class D_Robo {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int l = scanner.nextInt();
        final int c = scanner.nextInt();

        final int[][] grid = new int[l + 1][c + 1];
        final int startA = scanner.nextInt();
        final int startB = scanner.nextInt();

        for (int i = 1; i <= l; i++)
            for (int j = 1; j <= c; j++)
                grid[i][j] = scanner.nextInt();

        // Direcoes: Norte, Sul, Leste, Oeste
        final int[] dl = {-1, 1, 0, 0};
        final int[] dc = {0, 0, 1, -1};

        int currL = startA;
        int currC = startB;
        int prevL = -1;
        int prevC = -1;

        // Percorre o caminho ate nao ter mais onde ir
        while (true) {
            boolean moveu = false;
            for (int d = 0; d < 4; d++) {
                int nextL = currL + dl[d];
                int nextC = currC + dc[d];

                if (nextL < 1 || nextL > l || nextC < 1 || nextC > c) continue;
                if (grid[nextL][nextC] != 1) continue;
                if (nextL == prevL && nextC == prevC) continue; // nao voltar

                prevL = currL;
                prevC = currC;
                currL = nextL;
                currC = nextC;
                moveu = true;
                break;
            }
            if (!moveu) break;
        }

        System.out.println(currL + " " + currC);
    }
}
