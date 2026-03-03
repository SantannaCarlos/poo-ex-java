package br.edu.ifsp.maratona;

import java.util.Scanner;

/*
 * Problema B - Huaauhahhuahau
 * https://neps.academy/br/exercise/118
 *
 * Extrai apenas as vogais da string e verifica se formam palindromo.
 * Saida: "S" se palindromo, "N" caso contrario.
 */
public class B_Huaauhahhuahau {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final String risada = scanner.nextLine();

        // Extrair apenas as vogais
        final StringBuilder vogais = new StringBuilder();
        for (char c : risada.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vogais.append(c);
            }
        }

        // Verificar se e palindromo
        final String vogaisStr = vogais.toString();
        final String vogaisRev = vogais.reverse().toString();

        System.out.println(vogaisStr.equals(vogaisRev) ? "S" : "N");
    }
}
