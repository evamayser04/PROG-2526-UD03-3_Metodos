/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package a01;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A01 {
    static void eco(int n){
        for(int i = 0; i < n; i++){
            System.out.println("Eco...");
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dame el numero:");
        int veces = sc.nextInt();
        
        eco(veces);
    }
}
