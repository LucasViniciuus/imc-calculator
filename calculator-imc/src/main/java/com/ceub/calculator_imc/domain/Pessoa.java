package com.ceub.calculator_imc.domain;

import com.ceub.calculator_imc.enums.CategoriaIMC;
import com.ceub.calculator_imc.utils.CalculadoraIMC;

import static com.ceub.calculator_imc.utils.CalculadoraRecursiva.calcularPotencia;

public class Pessoa extends PessoaBase implements CalculadoraIMC {

    private Double peso;
    private Double altura;
    private boolean isActive;

    public Pessoa(String nome, int idade, Double peso, Double altura, boolean isActive) {
        super(nome, idade);
        this.peso = peso;
        this.altura = altura;
        this.isActive = isActive;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        Double pesoMinimo = 0.0;
        if (peso < pesoMinimo) {
            throw new IllegalArgumentException("O peso não pode ser negativo. Ele deve ser maior que " + pesoMinimo);
        }
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public Double calcularImc(Double peso, Double altura) {
        return peso / calcularPotencia(altura, 2);
    }

    @Override
    public String classificarImc(Double imc) {
        if (imc < 18.5) return CategoriaIMC.ABAIXO_DO_PESO;
        else if (imc < 25.0) return CategoriaIMC.PESO_NORMAL;
        else if (imc < 30.0) return CategoriaIMC.SOBREPESO;
        else if (imc < 35.0) return CategoriaIMC.OBESIDADE_GRAU_I;
        else if (imc < 40.0) return CategoriaIMC.OBESIDADE_GRAU_II;
        else
            return CategoriaIMC.OBESIDADE_GRAU_III;
    }

    @Override
    public String exibirPerfil() {
        Double imc = calcularImc(this.peso, this.altura);
        String classificacao = classificarImc(imc);

        return "Nome: " + this.nome + "\n" +
                "Idade: " + this.idade + "\n" +
                "Peso: " + this.peso + "\n" +
                "Altura: " + this.altura + "\n" +
                "IMC: " + String.format("%.2f", imc) + "\n" +
                "Classificação IMC: " + classificacao;
    }
}
