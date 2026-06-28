package com.ceub.calculator_imc.services;

import com.ceub.calculator_imc.domain.Historico;
import com.ceub.calculator_imc.domain.Pessoa;

public class SistemaIMC {
    private Historico historico = new Historico();

    public void processar(Pessoa pessoa) {
        Double imcCalculado = pessoa.calcularImc(pessoa.getPeso(), pessoa.getAltura());
        String classificacaoImc = pessoa.classificarImc(imcCalculado);
        String retorno = formatarRetorno(pessoa, imcCalculado, classificacaoImc);

        historico.adicionarRegistro(retorno);
        System.out.println(retorno);
    }

    public void exibirHistorico() {
        historico.exibirHistorico();
    }

    public void buscarUltimoRegistroCadastrado() {
        String ultimoRegistro = historico.obterUltimoRegistro();
        System.out.println("Último registro cadastrado:");
        System.out.println(ultimoRegistro);
    }


    private String formatarRetorno(Pessoa pessoa, Double imcCalculado, String classificacaoImc) {
        return String.format(
                "Nome: %s%nIMC: %.2f%nClassificação: %s",
                pessoa.getNome(),
                imcCalculado,
                classificacaoImc
        );
    }
}
