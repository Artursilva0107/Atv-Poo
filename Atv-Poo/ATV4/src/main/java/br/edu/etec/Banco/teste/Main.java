/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Banco.teste;

import br.edu.etec.Banco.model.Gerente;
import br.edu.etec.Banco.model.Vendedor;

/**
 *
 * @author artur
 */
public class Main {
    public static void Main(String[] args){
       Gerente gerente = new Gerente(1500,1000);
       Vendedor vendedor = new Vendedor(1500,500);
    
   
       gerente.CalcularSalario();
       vendedor.CalcularSalario();
    }
}
