/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg5_2;

import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class JumlahBilangan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        int n;
        double total = 0;

        System.out.print("Masukkan jumlah bilangan: ");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Bilangan ke-" + i + ": ");
            double bilangan = input.nextDouble();
            total += bilangan;
        }

        double rata = total / n;
        System.out.println("Total jumlah bilangan = " + total);
        System.out.println("Rata-rata = " + rata);
    }
    
}
