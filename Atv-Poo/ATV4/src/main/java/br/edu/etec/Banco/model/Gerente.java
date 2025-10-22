/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Banco.model;

/**
 *
 * @author artur
 */
public class Gerente extends Funcionario{
    
    
int AdicionalGerente;
     


 public Gerente(int Salario) {
        super(Salario);
    }
 
    public Gerente(int AdicionalGerente, int Salario) {
        super(Salario);
        this.AdicionalGerente = AdicionalGerente;
    }
    
    @Override
    public void CalcularSalario(){
    Salario = Salario + AdicionalGerente;
    System.out.println("O salario do gerente é :" + Salario);
    
    }
}
