/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Taller {

    public static void main(String[] args) {
      
           Scanner sc=new Scanner(System.in);
    
        int c,i,b;
        int xc=4;
        int xi=1;
        int xb=0;
        int total;
        
        System.out.println("ingrese numero de respuesta correcta: ");
        c= sc.nextInt();
        System.out.println("ingrese numero de respuesta incorrecta: ");
        i= sc.nextInt();
        System.out.println("ingrese numero de respuesta en blanco: ");
        b= sc.nextInt();
        
        xc= c * xc;
        xi= i * xi;
        xb= b * xb;
        
        total= xc+xi+xb;
        
        System.out.println("los respuesta corretas es: "+xc);
        System.out.println("los respuesta icorrecta es: "+xi);
        System.out.println("los respuesta en blanco es: "+xb);
        System.out.println("el total de respuesta es: "+total);
    }
}
