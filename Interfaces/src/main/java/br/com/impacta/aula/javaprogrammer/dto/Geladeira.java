package br.com.impacta.aula.javaprogrammer.dto;

import br.com.impacta.aula.javaprogrammer.model.Eletrodomestico;

public class Geladeira implements Eletrodomestico {
    @Override
    public void ligar() {
        System.out.println("Ligando o Geladeira");
    }

    @Override
    public void desligar() {
      System.out.println("Desligando o Geladeira");
    }
}
