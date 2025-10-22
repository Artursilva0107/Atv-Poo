/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.edu.etec.musica.teste;

import br.edu.etec.musica.model.Guitarra;
import br.edu.etec.musica.model.piano;

/**
 *
 * @author artur
 */
public class Main {
    public static void main(String[]args){
    
   
    Guitarra guitarra = new Guitarra("Cordas");
     piano Piano = new piano("Teclado");
    
     
     
    guitarra.Mostrarpeca();
    guitarra.Fazersom();
   Piano.Mostrarpeca();
    Piano.Fazersom();
    }
}
