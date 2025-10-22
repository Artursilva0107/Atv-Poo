/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Forma.model;

/**
 *
 * @author Admin
 */
public class Retangulo {
   private Double Base;
   private Double Altura;

    public Double getBase() {
        return Base;
    }

    public void setBase(Double Base) {
        this.Base = Base;
    }

    public Double getAltura() {
        return Altura;
    }

    public void setAltura(Double Altura) {
        this.Altura = Altura;
    }


   //construtor
    public Retangulo(Double Base, Double Altura) {
        this.Base = Base;
        this.Altura = Altura;
    }
    
    
    public double CalcularArea(){
          
    
    double area = Base * Altura;
    System.out.println("O Resultado da área do retângulo é: " + area);
    return area;


     
       
    }
}
