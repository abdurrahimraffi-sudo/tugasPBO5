/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg5_7;

/**
 *
 * @author F E Y
 */
public class IncrementWhile {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("Menggunakan i++:");
        while (i < 5) {
            System.out.println(i++);
        }

        i = 0;
        System.out.println("\nMenggunakan ++i:");
        while (i < 5) {
            System.out.println(++i);
        }
    }
    
}
