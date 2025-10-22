/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Banco.model;

/**
 *
 * @author artur
 */
public class Vendedor extends Funcionario {
   int AdicionalVendedor;
   
   
    public Vendedor(int Salario, int AdicionalVendedor) {
        super(Salario);
        
        this.AdicionalVendedor = AdicionalVendedor;
    }
  
   
    @Override
    public void CalcularSalario(){
        Salario = Salario + AdicionalVendedor;
        System.out.println("O salario Atual do vendedor é :"+ Salario);
    }

}
