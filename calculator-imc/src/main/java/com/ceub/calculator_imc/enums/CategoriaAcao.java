package com.ceub.calculator_imc.enums;

import java.util.Arrays;

public enum CategoriaAcao {

    CADASTRAR_PESSOA_COMUM(1),
    CADASTRAR_ATLETA(2),
    CALCULAR_EXIBINDO_IMC(3),
    EXIBIR_HISTORICO(4),
    SAIR(5),
    UNKNOWN(-1);

    private int ordem;

    CategoriaAcao(int ordem) {
        this.ordem = ordem;
    }

    public static CategoriaAcao selecionarEscolha(int ordem) {
        return Arrays.stream(CategoriaAcao.values())
                .filter(escolha -> escolha.ordem == ordem)
                .findFirst()
                .orElseGet(() -> UNKNOWN);
    }
}
