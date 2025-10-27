/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.unl.cc.fracction.math.fractionFuction;

import edu.unl.cc.fracction.Fracction;
import javax.swing.JOptionPane;

/**
 *
 * @author Carlos Zumba
 */
public class FractionFuction {

    private int numerador;
    private int denominador;

    //Cosntructor
    /**
     *
     * @param numerador
     * @param denominador
     */
    public FractionFuction(int numerador, int denominador) {
        if (denominador == 0) {
            System.out.println("Error: El denominador no puede ser cero. Se asignará denominador = 1");
            this.denominador = 1;
        } else {
            this.denominador = denominador;
        }
        this.numerador = numerador;
    }

    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    // Mostrar fracción en formato estándar
    public void mostrarFraccion() {
        System.out.println(numerador + "/" + denominador);
        
    }
    
    // Mostrar valor decimal aproximado
    public void mostrarValorDecimal() {
        double valor = (double) numerador / denominador;
        System.out.println("Valor decimal: " + valor);
    }
    

    //Aritmetica
    public FractionFuction sumar(FractionFuction o) {
        int n = this.numerador * o.denominador + o.numerador * this.denominador;
        int d = this.denominador * this.numerador;

        return new FractionFuction(n, d);
    }

    public FractionFuction restar(FractionFuction o) {
        int n = this.numerador * o.denominador - o.numerador * this.denominador;
        int d = this.denominador * o.numerador;

        return new FractionFuction(n, d);
    }

    public FractionFuction multiplicar(FractionFuction o) {
        int n = this.numerador * o.numerador;
        int d = this.denominador * o.denominador;

        return new FractionFuction(n, d);
    }

    public FractionFuction dividir(FractionFuction o) {
        if (o.numerador == 0) {
            //JOptionPane.showMessageDialog(null, "No se puede dividir entre una fracion con un numerador 0.");
            System.out.println("Error: no se puede dividir entre una fraccion con un numerador 0.");
        }
        int n = this.numerador * this.denominador;
        int d = this.denominador * this.numerador;

        return new FractionFuction(n, d);
    }

    // Invertir la fracción (intercambiar numerador y denominador)
    public FractionFuction invertir() {
        if (this.numerador == 0) {
            System.out.println("Error: No se puede invertir una fracción con numerador cero");
            return this;
        }
        return new FractionFuction(this.denominador, this.numerador);
    }

    // Obtener fracción inversa
    public FractionFuction obtenerInversa() {
        return invertir();
    }

   // Calcular el MCD (Máximo Común Divisor) usando el algoritmo de Euclides
    private int calcularMCD(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    // Simplificar la fracción
    public FractionFuction simplificar() {
        int mcd = calcularMCD(numerador, denominador);
        return new FractionFuction(numerador / mcd, denominador / mcd);
    }
}
