/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.musica.model;

/**
 *
 * @author artur
 */
public interface InstrumentoMusical {

    public default void Fazersom(){ 
        System.out.println("O instrumento toca alguma musica !!");
    }
    public default void Mostrarpeca(){
    System.out.println("Fala o nome da peça instrumental selecionada");
    }
}