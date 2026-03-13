/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a06;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A06 {
public static void muestraPares(int n){
        for(int i = 1; i <= n; i++){
            System.out.println(i * 2);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dame el número");
        int num = sc.nextInt();
        
        muestraPares(num);
    }
}
