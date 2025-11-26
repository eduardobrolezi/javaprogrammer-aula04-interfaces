package br.com.impacta.aula.javaprogrammer.dto;

import br.com.impacta.aula.javaprogrammer.model.Eletrodomestico;

public class Microondas implements Eletrodomestico {
    @Override
    public void ligar() {
        System.out.println("Ligando o Microondas");
    }
    @Override
    public void desligar() {
       System.out.println("Desligando o Microondas");
    }

}
