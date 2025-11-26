package br.com.impacta.aula.javaprogrammer.dto;

import br.com.impacta.aula.javaprogrammer.model.Eletrodomestico;

public class Televisao implements Eletrodomestico {
    public void ligar() {
     System.out.println("Ligando o Televisao");
    }
    public void desligar() {
    System.out.println("Desligando o Televisao");
    }
}