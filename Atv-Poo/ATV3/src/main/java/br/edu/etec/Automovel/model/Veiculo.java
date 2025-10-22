/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Automovel.model;

/**
 *
 * @author artur
 */
public class Veiculo {
    
    
     String Nome;

    public Veiculo(String Nome) {
        this.Nome = Nome;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }
    
    
    public void NomeV(){
        System.out.println("O nome do veiculo é :"+ Nome);
    
    }
    
    public void Mover(){
    
 System.out.println("Veiculo se move !");
    }
}
