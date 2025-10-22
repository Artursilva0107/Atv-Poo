/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Forma.model;

/**
 *
 * @author Admin
 */
public class Circulo extends forma {
    double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }


    
    
   
public void CalcularArea() {
    double area = Math.PI*raio; 
    System.out.println("A área do círculo é: " + area);
}
}
