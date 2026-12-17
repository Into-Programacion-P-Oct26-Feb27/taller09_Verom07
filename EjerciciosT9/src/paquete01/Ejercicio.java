/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int tamanio;

        System.out.println("Ingrese el número de elementos que desea ingresar:");
        tamanio = entrada.nextInt();
        entrada.nextLine();

        String[] marca = new String[tamanio];
        String valor;
        String acumulador = "Marcas:\n"; 

        for (int i = 0; i < marca.length; i++) {
            System.out.println("Ingrese la marca de carro que desee:");
            valor = entrada.nextLine();

            char inicial = valor.charAt(0);
            String inicialDos = String.valueOf(inicial).toUpperCase();
            if (inicialDos.equals("A") || inicialDos.equals("C") || inicialDos.equals("T")) {
                System.out.println("Ingrese la marca de nuevo");
                i--;
            } else {
                marca[i] = valor;
                acumulador = String.format("%s%d. %s\n", acumulador, (i+1), marca[i]);
            }
        }
        System.out.printf("%s",acumulador); 
    }

}
