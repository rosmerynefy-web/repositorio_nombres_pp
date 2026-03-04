/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Calculo {
 public static void main(String[] args){
 String vendedor;    
 double venta1,venta2,venta3,venta4,tv,promedio;
    Scanner lectura=new Scanner(System.in); 
    System.out.println("Ingresar nombre del vendedor:");
    vendedor=lectura.next();
    System.out.print("Ingresar venta1:");
    venta1=lectura.nextDouble();
    System.out.print("Ingresar venta2:");
    venta2=lectura.nextDouble();
    System.out.print("Ingresar venta3:");
    venta3=lectura.nextDouble();
    System.out.print("Ingresar venta4:");
    venta4=lectura.nextDouble();
    tv=venta1+venta2+venta3+venta4;
    promedio=tv/4;
    System.out.println("El total de ventas es:"+tv);
    System.out.println("El promedio es:"+promedio);
 }  

}

