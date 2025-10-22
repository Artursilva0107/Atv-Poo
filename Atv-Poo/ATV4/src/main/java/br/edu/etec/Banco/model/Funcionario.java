/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Banco.model;

/**
 *
 * @author artur
 */
public class Funcionario {
    
    int Salario;

    public Funcionario(int Salario) {
        this.Salario = Salario;
    }

    public int getSalario() {
        return Salario;
    }

    public void setSalario(int Salario) {
        this.Salario = Salario;
    }
   
  
    public void CalcularSalario(){
    
    System.out.println("Calcular Salarios !!!");
    }
}
