package br.com.impacta.aula.javaprogrammer.main;

import br.com.impacta.aula.javaprogrammer.dto.Geladeira;
import br.com.impacta.aula.javaprogrammer.dto.Microondas;
import br.com.impacta.aula.javaprogrammer.dto.Televisao;
import br.com.impacta.aula.javaprogrammer.model.Eletrodomestico;

public class Executable {
    public static void main(String[] args) {
        Eletrodomestico aparelho;

        aparelho = new Geladeira();
        aparelho.ligar();

        aparelho = new Televisao();
        aparelho.ligar();

        aparelho = new Microondas();
        aparelho.ligar();

    }


}
