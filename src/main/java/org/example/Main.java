package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String verde="\u001B[32m ";
        String rojo="\u001B[31m ";
        String amarillo="\u001B[33m ";
        String azul="\u001B[34m ";
        String negro="\u001B[30m ";


        System.out.println(verde+ "**** FABRICA DE LICORES DE ANTIOQUIA\uD83E\uDD42");
        System.out.println("*****************************************");
        Scanner leerDato = new Scanner(System.in);

        System.out.println("Bienvenido: ");
        System.out.println("Ingresa tu usuario\uD83D\uDC68: ");
        String nombreUsuario=leerDato.nextLine();
        System.out.println("Ingresa tu contraseña\uD83D\uDD10: ");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println(azul+"El usuario ingresado fue: "+nombreUsuario);
        System.out.println(azul+"La contraseña ingresada fue: "+contraseñaUsuario);


    }
}