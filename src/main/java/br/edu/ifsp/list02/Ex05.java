package br.edu.ifsp.list02;

import java.util.Scanner;

public class Ex05 {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        // leia A e A alturas
        final Ex05 ex05 = new Ex05();
        System.out.println("use compute() directly");
    }

    int compute(int[] velas) {
        int max = velas[0];
        for (int h : velas)
            if (h > max) max = h;

        int count = 0;
        for (int h : velas)
            if (h == max) count++;

        return count;
    }
}
