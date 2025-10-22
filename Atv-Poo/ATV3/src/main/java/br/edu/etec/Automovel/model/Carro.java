/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Automovel.model;

/**
 *
 * @author artur
 */
public class Carro extends Veiculo{

    public Carro(String Nome) {
        super(Nome);
    }
     
@Override
public void NomeV(){
    System.out.println("O Veiculo:"+ Nome);
}
@Override
    public void Mover(){
        System.out.println("Carro se desloca pra algum lado!!!");
    }
}
