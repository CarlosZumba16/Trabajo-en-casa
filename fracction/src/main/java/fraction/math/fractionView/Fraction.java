/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fraction.math.fractionView;

import edu.unl.cc.fracction.math.fractionFuction.FractionFuction;
import java.util.Scanner;

/**
 *
 * @author Carlos Zumba
 */
public class Fraction {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE FRACCIONES ===\n");

        // Crear fracción con dos números enteros
        System.out.print("Ingrese el numerador: ");
        int num1 = scanner.nextInt();
        System.out.print("Ingrese el denominador: ");
        int den1 = scanner.nextInt();

        FractionFuction f1 = new FractionFuction(num1, den1);

        System.out.println("\n--- Fracción creada ---");
        System.out.print("Formato estándar: ");
        f1.mostrarFraccion();
        f1.mostrarValorDecimal();

        // Crear segunda fracción para operaciones
        System.out.println("\n--- Crear segunda fracción para operaciones ---");
        System.out.print("Ingrese el numerador: ");
        int num2 = scanner.nextInt();
        System.out.print("Ingrese el denominador: ");
        int den2 = scanner.nextInt();

        FractionFuction f2 = new FractionFuction(num2, den2);
        System.out.print("Segunda fracción: ");
        f2.mostrarFraccion();

        // Operaciones aritméticas
        System.out.println("\n--- OPERACIONES ARITMÉTICAS ---");

        FractionFuction suma = f1.sumar(f2);
        System.out.print("Suma: ");
        suma.mostrarFraccion();

        FractionFuction resta = f1.restar(f2);
        System.out.print("Resta: ");
        resta.mostrarFraccion();

        FractionFuction multiplicacion = f1.multiplicar(f2);
        System.out.print("Multiplicación: ");
        multiplicacion.mostrarFraccion();

        FractionFuction division = f1.dividir(f2);
        System.out.print("División: ");
        division.mostrarFraccion();

        // Invertir fracción
        System.out.println("\n--- INVERTIR FRACCIÓN ---");
        System.out.print("Fracción original: ");
        f1.mostrarFraccion();
        FractionFuction invertida = f1.invertir();
        System.out.print("Fracción invertida: ");
        invertida.mostrarFraccion();

        // Obtener fracción inversa
        System.out.println("\n--- FRACCIÓN INVERSA ---");
        FractionFuction inversa = f1.obtenerInversa();
        System.out.print("Inversa de ");
        f1.mostrarFraccion();
        System.out.print("Es: ");
        inversa.mostrarFraccion();

        // Simplificar fracción
        System.out.println("\n--- SIMPLIFICAR FRACCIÓN ---");
        System.out.print("Fracción antes de simplificar: ");
        suma.mostrarFraccion();
        FractionFuction simplificada = suma.simplificar();
        System.out.print("Fracción simplificada: ");
        simplificada.mostrarFraccion();

        scanner.close();

    }

}
