/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg5_1;

import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class MaxMin {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka, terbesar, terkecil;

        System.out.print("Masukkan bilangan ke-1: ");
        angka = input.nextInt();
        terbesar = angka;
        terkecil = angka;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            angka = input.nextInt();

            if (angka > terbesar)
                terbesar = angka;
            if (angka < terkecil)
                terkecil = angka;
        }

        System.out.println("\nBilangan terbesar: " + terbesar);
        System.out.println("Bilangan terkecil: " + terkecil);
    }
    
}
