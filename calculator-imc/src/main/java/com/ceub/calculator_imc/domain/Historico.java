package com.ceub.calculator_imc.domain;

import java.util.ArrayList;
import java.util.List;

public class Historico {
    private List<String> registros = new ArrayList<>();

    public void adicionarRegistro(String registro) {
        registros.add(registro);
    }

    public void exibirHistorico() {
        if (registros.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        }

        System.out.println("Histórico de registros:");
        for (String registro : registros) {
            System.out.println(registro);
        }
    }

    public String obterUltimoRegistro() {
        if (registros.isEmpty()) {
            return "Nenhum registro encontrado.";
        }
        return registros.get(registros.size() - 1);
    }
}
