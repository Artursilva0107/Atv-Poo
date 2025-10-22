/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.animal.teste;

import br.edu.etec.animal.modelo.Animal;
import br.edu.etec.animal.modelo.Cachorro;
import br.edu.etec.animal.modelo.Gato;

/**
 *
 * @author Admin
 */
public class main {
    public static void main(String[] args) {
        
        Animal ch = new Cachorro();
        Animal gt = new Gato();     
        
       
        ch.FazerSom();
        gt.FazerSom(); 
    }
}