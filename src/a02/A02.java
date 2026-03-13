/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a02;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A02 {
    static void entre(int a, int b) {
        for (int i = a + 1; i < b; i++) {
            System.out.println(i);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dame dos números: ");
        int primero = sc.nextInt();
        int segundo = sc.nextInt();

        if (primero < segundo) {
            entre(primero, segundo);
        } else {
            entre(segundo, primero);
        }
    }     
}   
