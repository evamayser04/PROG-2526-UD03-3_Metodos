/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a10;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A10 {
    static int fibonacci(int n){
        int resultado;
        
        if(n == 0 || n == 1){
            resultado = 1;
        } else {
            resultado = fibonacci(n - 1) + fibonacci(n - 2);
        }
        
        return resultado;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el valor de n:");
        int n = sc.nextInt();

        int resultado = fibonacci(n);
        System.out.println("El término " + n + " de Fibonacci es: " + resultado);
    }
}
