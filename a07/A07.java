/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a07;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A07 {
    public static int calcularSegundos(int dias, int horas, int minutos){
        int segundosDias = dias * 24 * 60 * 60;
        int segundosHoras = horas * 60 * 60;
        int segundosMinutos = minutos * 60;

        int totalSegundos = segundosDias + segundosHoras + segundosMinutos;

        return totalSegundos;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime los días:");
        int d = sc.nextInt();

        System.out.println("Dime las horas:");
        int h = sc.nextInt();

        System.out.println("Dime los minutos:");
        int m = sc.nextInt();

        int resultado = calcularSegundos(d, h, m);
        System.out.println("Total de segundos = " + resultado);
    }
}
