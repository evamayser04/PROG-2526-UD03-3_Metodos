/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a03;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A03 {
    static void cilindro(int opcion, double radio, double altura) {

        if (opcion == 1) {
        double area = 2 * Math.PI * radio * (altura + radio);
        System.out.println("Área: " + area);
        }
        else if (opcion == 2) {
            double volumen = Math.PI * radio * radio * altura;
            System.out.println("Volumen: " + volumen);
        }
        else {
            System.out.println("Opción no válida");
            }
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Elige opción (1 = área, 2 = volumen): ");
        int op = sc.nextInt();

        System.out.print("Dame el radio: ");
        double r = sc.nextDouble();

        System.out.print("Dame la altura: ");
        double h = sc.nextDouble();

        cilindro(op, r, h);
    }
}
