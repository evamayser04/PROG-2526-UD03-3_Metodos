/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04;
import java.util.Scanner;
/**
 *
 * @author evama
 */
public class A04 {
    static int maximo(int a, int b){
      int max;
      if(a > b) {
          max = a;
      } else{
          max = b;
        }
      return(max);
    } 
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
         
        System.out.println("Dame un numero");
        int num1 = sc.nextInt();
        
        System.out.println("Dame otro numero");
        int num2 = sc.nextInt();
        
        System.out.println("El numero mas grande es:" + maximo(num1, num2));
    }
}

