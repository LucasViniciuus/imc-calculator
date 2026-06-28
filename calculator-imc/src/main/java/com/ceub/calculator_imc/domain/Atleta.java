package com.ceub.calculator_imc.domain;
public class Atleta extends Pessoa {

    private String modalidade;

    @Override
    public String exibirPerfil() {
        return super.exibirPerfil() + "\nModalidade: " + modalidade;

    }

    public Atleta(String nome, int idade, Double peso, Double altura, boolean isActive, String modalidade) {
        super(nome, idade, peso, altura, isActive);
        this.modalidade = modalidade;
    }

    @Override
    public String classificarImc(Double imc) {

        if (imc < 20.0) {
            return "Abaixo do ideal para atleta";
        }
        else if (imc < 27.0) {
            return "Ideal para atleta";
        }
        return "Acima do ideal para atleta";
    }
}