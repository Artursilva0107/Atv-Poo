/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Automovel.model;

/**
 *
 * @author artur
 */
public class Bicicleta extends Veiculo {

    public Bicicleta(String Nome) {
        super(Nome);
    }
  
 @Override
public void NomeV(){
    System.out.println("O veiculo:"+ Nome);
}
   @Override
    public void Mover(){
    System.out.println("Bike se desloca pra alguma direcao !!!!");
    
    }
}
