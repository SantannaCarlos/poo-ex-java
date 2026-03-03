package br.edu.ifsp.list02;

import java.util.Scanner;
import java.util.StringJoiner;

public class Ex03 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int[] firstFive = new int[5];
        for (int i = 0; i < 5; i++) firstFive[i] = scanner.nextInt();

        // leia mais inteiros até um sentinela ou fim
        final Ex03 ex03 = new Ex03();
        System.out.println("use compute() directly");
    }

    String compute(int[] firstFive, int[] otherInts) {
        // Valida: firstFive deve ter 5 elementos sem repetições
        if (firstFive.length != 5) return "Erro";
        for (int i = 0; i < firstFive.length; i++)
            for (int j = i + 1; j < firstFive.length; j++)
                if (firstFive[i] == firstFive[j]) return "Erro";

        // Array de trabalho com 10 posições
        int[] arr = new int[10];
        int size = 5;
        for (int i = 0; i < 5; i++) arr[i] = firstFive[i];

        StringBuilder sb = new StringBuilder();
        // Imprime estado inicial
        sb.append(arrayToString(arr, size));

        for (int num : otherInts) {
            int foundIndex = -1;
            for (int i = 0; i < size; i++) {
                if (arr[i] == num) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex >= 0) {
                // Remove: desloca elementos à esquerda
                for (int i = foundIndex; i < size - 1; i++)
                    arr[i] = arr[i + 1];
                size--;
                if (size == 0) break; // parou vazio, sem imprimir
                sb.append("\n").append(arrayToString(arr, size));
            } else {
                // Adiciona após o último
                arr[size] = num;
                size++;
                sb.append("\n").append(arrayToString(arr, size));
                if (size == 10) break; // parou cheio
            }
        }

        return sb.toString();
    }

    private String arrayToString(int[] arr, int size) {
        StringJoiner sj = new StringJoiner(" ");
        for (int i = 0; i < size; i++) sj.add(String.valueOf(arr[i]));
        return sj.toString();
    }
}
