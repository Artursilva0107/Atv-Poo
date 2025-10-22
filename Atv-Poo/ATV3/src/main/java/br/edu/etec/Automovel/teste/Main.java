/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Automovel.teste;

import br.edu.etec.Automovel.model.Bicicleta;
import br.edu.etec.Automovel.model.Carro;

/**
 *
 * @author artur
 */
public class Main {
    public static void main(String[]args){
    Carro carro = new Carro("Fiat");
    Bicicleta bike = new Bicicleta("Caloi");
    
   carro.NomeV();
   carro.Mover();
   bike.NomeV();
   bike.Mover();
    }
}
