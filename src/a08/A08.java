/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a08;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A08 {
    static int maximo(int a, int b){
        int max;
        if(a > b){
            max = a;
        } else {
            max = b;
        }
        return max;
    }

    static int maximo(int a, int b, int c){
        int max = a;
        if(b > max){
            max = b;
        }
        if(c > max){
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dame un numero");
        int num1 = sc.nextInt();

        System.out.println("Dame otro numero");
        int num2 = sc.nextInt();

        System.out.println("Dame un tercer numero");
        int num3 = sc.nextInt();

        System.out.println("El numero mas grande de dos es: " + maximo(num1, num2));
        System.out.println("El numero mas grande de tres es: " + maximo(num1, num2, num3));
    }
}
