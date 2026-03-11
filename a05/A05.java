/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a05;
/**
 *
 * @author evama
 */
public class A05 {
    public static boolean vocal(char voc){
      return voc == 'a' || voc == 'e' || voc == 'i' || voc == 'o' || voc == 'u';
}
    public static void main(String[] args) {
       char letra1 = 'c'; 
       char letra2 = 'd';
       
       System.out.println(letra1 + " es vocal?" + vocal(letra1));
       System.out.println(letra2 + " es vocal?" + vocal(letra2));
    } 
}
