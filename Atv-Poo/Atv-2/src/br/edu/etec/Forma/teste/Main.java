/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Forma.teste;

import br.edu.etec.Forma.model.Circulo;
import br.edu.etec.Forma.model.Retangulo;

/**
 *
 * @author Admin
 */
public class Main {
      public static void main(String[] args) {
         Retangulo retangulo = new Retangulo (1.2 ,2.2);
         Circulo circulo = new Circulo (1.0);
         
         circulo.CalcularArea();
         retangulo.CalcularArea();
      }
}
