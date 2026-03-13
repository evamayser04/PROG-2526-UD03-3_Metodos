/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a09;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A09Iterativa {
    static double potenciaIterativa(double a, int n){
        double resultado = 1;

        for(int i = 1; i <= n; i++){
            resultado = resultado * a;
        }

        return resultado;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la base (a):");
        double a = sc.nextDouble();

        System.out.println("Introduce el exponente (n):");
        int n = sc.nextInt();

        double valor = potenciaIterativa(a, n);
        System.out.println(a + " elevado a " + n + " es: " + valor);
    }
}
