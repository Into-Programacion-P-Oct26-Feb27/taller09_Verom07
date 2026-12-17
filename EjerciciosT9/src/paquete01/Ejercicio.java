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

        System.out.println("Ingrese el número de elmentos que desea ingresar:");
        tamanio = entrada.nextInt();
        int[] arreglo1 = new int[tamanio];
        
        int suma = 0;
        double promedio;
        String acumulador = "";
        
        
        String valor;
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingrese la marca de carro que desee:");
            valor = entrada.nextLine();
            char inicial = valor.charAt(0);
            String inicialDos = String.valueOf(inicial); 
            if (inicialDos.equals("A")) {
                
            }
            
        }

        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n",
                    acumulador, i, arreglo1[i]);
        }
        acumulador = String.format("%sLa suma total es: %d\n",
                acumulador, suma);
        promedio = (double) suma / arreglo1.length;
        
        acumulador = String.format("%sPromedio: %.2f\n", acumulador, promedio);
        System.out.printf("%s\n",
                acumulador);
        }

}
