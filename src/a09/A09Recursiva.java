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
public class A09Recursiva {
    static double potenciaRecursiva(double a, int n){
        double resultado;

        if(n == 0){ // caso base: cualquier número^0 = 1
            resultado = 1;
        } else { // caso recursivo
            resultado = a * potenciaRecursiva(a, n - 1);
        }

        return resultado; // un solo return
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la base (a):");
        double a = sc.nextDouble();

        System.out.println("Introduce el exponente (n):");
        int n = sc.nextInt();

        double valor = potenciaRecursiva(a, n);
        System.out.println(a + " elevado a " + n + " es: " + valor);
    }
}
