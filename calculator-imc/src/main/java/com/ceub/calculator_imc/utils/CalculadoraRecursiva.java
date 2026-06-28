package com.ceub.calculator_imc.utils;

public class CalculadoraRecursiva {
    public static double calcularPotencia(double base, int exp) {
        if (exp == 0) return 1;
        return base * calcularPotencia(base, exp - 1);
    }
}
