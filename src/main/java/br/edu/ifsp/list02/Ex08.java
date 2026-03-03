package br.edu.ifsp.list02;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Ex08 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final int n = scanner.nextInt();
        final int[] gifts = new int[n];
        for (int i = 0; i < n; i++) gifts[i] = scanner.nextInt();
        final Ex08 ex08 = new Ex08();
        System.out.println(ex08.compute(gifts));
    }

    String compute(int[] giftsWeights) {
        // Estado: diferença atual sumA - sumB. Inicia em 0.
        Set<Integer> reachable = new HashSet<>();
        reachable.add(0);

        for (int peso : giftsWeights) {
            Set<Integer> next = new HashSet<>();
            for (int diff : reachable) {
                int addToA = diff + peso;
                int addToB = diff - peso;
                if (Math.abs(addToA) <= 5) next.add(addToA);
                if (Math.abs(addToB) <= 5) next.add(addToB);
            }
            reachable = next;
            if (reachable.isEmpty()) return "N";
        }

        return "S";
    }
}
