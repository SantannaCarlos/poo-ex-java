package br.edu.ifsp.maratona;

import java.util.Scanner;

/*
 * Problema E - Bolsa de Valores
 * https://neps.academy/br/exercise/1325
 *
 * N dias, preco P[i] por acao. Cada compra custa C reais de taxa.
 * Pode comprar/vender multiplas vezes, mas so uma acao por vez.
 * Saida: lucro maximo possivel.
 *
 * DP: dp[0] = max lucro sem acao em maos
 *     dp[1] = max lucro segurando uma acao
 */
public class E_BolsaDeValores {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int n = scanner.nextInt();
        final int c = scanner.nextInt();

        final int[] precos = new int[n];
        for (int i = 0; i < n; i++) precos[i] = scanner.nextInt();

        // Estado inicial: sem acao = 0 lucro; comprando no dia 1 = -preco[0] - c
        long semAcao = 0;
        long comAcao = -precos[0] - c;

        for (int i = 1; i < n; i++) {
            long novoSemAcao = Math.max(semAcao, comAcao + precos[i]);
            long novoComAcao = Math.max(comAcao, semAcao - precos[i] - c);
            semAcao = novoSemAcao;
            comAcao = novoComAcao;
        }

        System.out.println(Math.max(semAcao, 0));
    }
}
