package com.ceub.calculator_imc.utils;

public interface CalculadoraIMC {

    Double calcularImc(Double peso, Double altura);

    String classificarImc(Double imc);
}
