/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.musica.model;

/**
 *
 * @author artur
 */
public class Guitarra implements InstrumentoMusical{
  private String PecaInstrumento;

    public Guitarra(String Instrumento) {
        this.PecaInstrumento = Instrumento;
    }

    public String getInstrumento() {
        return PecaInstrumento;
    }

    public void setInstrumento(String Instrumento) {
        this.PecaInstrumento = Instrumento;
    }
  
  
  
  @Override 
  public void Mostrarpeca(){
  System.out.println("A peça selecionada foi :" + PecaInstrumento );
   
  }
  
    @Override
    public void Fazersom() {
        System.out.println("Guitarra Toca Alguma nota!!!"  );
    }

  
}
