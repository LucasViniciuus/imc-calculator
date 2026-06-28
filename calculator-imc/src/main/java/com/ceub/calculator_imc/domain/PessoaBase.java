package com.ceub.calculator_imc.domain;

public abstract class PessoaBase {

    protected String nome;
    protected Integer idade;

    public PessoaBase(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public abstract String exibirPerfil();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}
