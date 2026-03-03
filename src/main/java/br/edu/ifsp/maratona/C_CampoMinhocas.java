package br.edu.ifsp.maratona;

import java.util.Scanner;

/*
 * Problema C - Campo de Minhocas
 * https://neps.academy/br/exercise/622
 *
 * Grid NxM de produtividades.
 * A maquina colhe a linha OU coluna com maior soma.
 * Saida: o maior valor entre a melhor linha e a melhor coluna.
 */
public class C_CampoMinhocas {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int n = scanner.nextInt();
        final int m = scanner.nextInt();

        final int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = scanner.nextInt();

        long melhorLinha = 0;
        for (int i = 0; i < n; i++) {
            long soma = 0;
            for (int j = 0; j < m; j++) soma += grid[i][j];
            if (soma > melhorLinha) melhorLinha = soma;
        }

        long melhorColuna = 0;
        for (int j = 0; j < m; j++) {
            long soma = 0;
            for (int i = 0; i < n; i++) soma += grid[i][j];
            if (soma > melhorColuna) melhorColuna = soma;
        }

        System.out.println(Math.max(melhorLinha, melhorColuna));
    }
}
