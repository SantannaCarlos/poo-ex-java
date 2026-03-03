package br.edu.ifsp.maratona;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/*
 * Problema A - Figurinhas da Copa
 * https://neps.academy/br/exercise/168
 *
 * N = total figurinhas, C = qtd carimbadas, M = qtd ja compradas
 * Linha 2: C numeros Xi (posicoes das figurinhas carimbadas)
 * Linha 3: M numeros Yi (figurinhas ja compradas, pode repetir)
 * Saida: quantas figurinhas carimbadas ainda FALTAM
 */
public class A_FigurinhasCopa {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);

        final int n = scanner.nextInt();
        final int c = scanner.nextInt();
        final int m = scanner.nextInt();

        // Figurinhas carimbadas do album
        final Set<Integer> carimbadas = new HashSet<>();
        for (int i = 0; i < c; i++) {
            carimbadas.add(scanner.nextInt());
        }

        // Figurinhas ja compradas
        final Set<Integer> compradas = new HashSet<>();
        for (int i = 0; i < m; i++) {
            compradas.add(scanner.nextInt());
        }

        // Conta as carimbadas que ainda nao foram compradas
        int faltam = 0;
        for (int x : carimbadas) {
            if (!compradas.contains(x)) faltam++;
        }

        System.out.println(faltam);
    }
}
