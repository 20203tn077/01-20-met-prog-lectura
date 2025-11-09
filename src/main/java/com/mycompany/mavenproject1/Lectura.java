/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author rcg
 */
import java.util.Scanner;
public class Lectura {
    public static void main(String args[]) {
        Scanner scan = new Scanner (System.in);
        String nombre;
        int edad;
        double estatura;
        System.out.println("Dame tu nombre");
        nombre = scan.next();
        System.out.println("Dame tu edad");
        edad = scan.nextInt();
        System.out.println("Dame tu estatura");
        estatura = scan.nextDouble();
        System.out.println("Tu nombre es: "+nombre);
        System.out.println("Tu edad es: "+edad);
        System.out.println("Tu estatura es: "+estatura);
    }
}
