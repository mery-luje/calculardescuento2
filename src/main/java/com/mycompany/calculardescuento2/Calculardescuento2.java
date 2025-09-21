/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculardescuento2;

/**
 *
 * @author Mery Luje
 */
public class Calculardescuento2 {
    
    public static double calculardescuento2(double montoTotal, double porcentajeDescuento) { // dos parámetros
        return montoTotal * (porcentajeDescuento / 100);
    }

    public static double calculardescuento2(double montoTotal) { // un solo parámetro para descuento por defecto 10%
        return calculardescuento2(montoTotal, 10); 
    }

    public static void main(String[] args) {
        double monto1 = 100.0; // para descuento por defecto 10%
        double monto2 = 100.0; // para descuento 21%

        double descuento1 = calculardescuento2(monto1);
        double total1 = monto1 - descuento1;
        System.out.println("Descuento aplicado (10% por defecto): " + descuento1); 
        System.out.println("Monto final a pagar: " + total1); //muestra el valor con descuento por defecto

        double descuento2 = calculardescuento2(monto2, 21); 
        double total2 = monto2 - descuento2;
        System.out.println("Descuento aplicado (21%): " + descuento2);
        System.out.println("Monto final a pagar: " + total2); // muestra valor a pagar con descuento del 21%
    }
}