package com.ceub.calculator_imc;

import com.ceub.calculator_imc.domain.Atleta;
import com.ceub.calculator_imc.domain.Pessoa;
import com.ceub.calculator_imc.enums.CategoriaAcao;
import com.ceub.calculator_imc.enums.TipoPessoa;
import com.ceub.calculator_imc.exceptions.EntradaInvalidaException;
import com.ceub.calculator_imc.services.SistemaIMC;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.InputMismatchException;
import java.util.Scanner;

@SpringBootApplication
public class CalculatorImcApplication {

	public static void main(String[] args) throws EntradaInvalidaException {
		SpringApplication.run(CalculatorImcApplication.class, args);
		exibirInterface();
		inicializarSistema();
	}
	private static void inicializarSistema() throws EntradaInvalidaException {
		Scanner sc = new Scanner(System.in);
		var sistema = new SistemaIMC();
		int opcaoEscolhida = -1;


			while (opcaoEscolhida != 5) {
				System.out.println("Escolha uma opção válida: ");

				try {
					opcaoEscolhida = lerInt(sc);
					final var categoria = CategoriaAcao.selecionarEscolha(opcaoEscolhida);

					switch (categoria) {
						case CADASTRAR_PESSOA_COMUM:
							var usuario = realizarQuestionario(sc, TipoPessoa.COMUM);
							sistema.processar(usuario);
							break;
						case CADASTRAR_ATLETA:
							var atleta = realizarQuestionario(sc, TipoPessoa.ATLETA);
							sistema.processar(atleta);
							break;
						case CALCULAR_EXIBINDO_IMC:
							sistema.buscarUltimoRegistroCadastrado();
							break;
						case EXIBIR_HISTORICO:
							sistema.exibirHistorico();
							break;
						case SAIR:
							System.out.println("-------------- Encerrando o sistema!!! -------------------");
							opcaoEscolhida = 5;
							break;
						default:
							System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
							break;
					}

				} catch (EntradaInvalidaException e) {
					System.out.println(e.getMessage());
				}
			}

	}

	private static void exibirInterface() {
		System.out.println("A calculadora está iniciando!\n");
		System.out.println("------------- Seja bem vindo usuário, vamos calcular o seu IMC! ------------\n");
		System.out.println("------------- A seguir, escolha a opção desejada: ---------------------\n");
		System.out.println("[1] Cadastrar Pessoa comum \n");
		System.out.println("[2] Cadastrar Atleta \n");
		System.out.println("[3] Calcular e exibir IMC da última pessoa cadastrada \n");
		System.out.println("[4] Exibir histórico de cálculos \n");
		System.out.println("[5] Encerrar o sistema \n");
	}
	private static Pessoa realizarQuestionario(Scanner sc, TipoPessoa tipoPessoa) {
		while (true) {
			try {
				System.out.print("Qual o nome a ser cadastrado? ");
				String nome = lerString(sc);

				System.out.print("Qual a sua idade? ");
				int idade = lerInt(sc);

				System.out.print("Qual o peso? ");
				double peso = lerDouble(sc);

				System.out.print("Qual a altura? ");
				double altura = lerDouble(sc);

				if (tipoPessoa == TipoPessoa.ATLETA) {
					System.out.print("Qual a modalidade do atleta? ");
					String modalidade = lerString(sc);
					return new Atleta(nome, idade, peso, altura, true, modalidade);
				}

				return new Pessoa(nome, idade, peso, altura, true);
			} catch (EntradaInvalidaException e) {
				System.out.println(e.getMessage());
				System.out.println("Por favor, tente novamente.");
			}
		}
	}

	private static int lerInt(Scanner sc) throws EntradaInvalidaException {
		try {
			int valor = sc.nextInt();
			sc.nextLine();
			return valor;
		} catch (InputMismatchException e) {
			sc.nextLine();
			throw new EntradaInvalidaException("Entrada inválida. Esperado um número inteiro.");
		}
	}

	private static double lerDouble(Scanner sc) throws EntradaInvalidaException {
		try {
			String entrada = sc.nextLine().replace(",", ".");
			return Double.parseDouble(entrada);
		} catch (NumberFormatException e) {
			throw new EntradaInvalidaException("Entrada inválida. Esperado um número decimal.");
		}
	}

	private static String lerString(Scanner sc) throws EntradaInvalidaException {
		try {
			return sc.next();
		} catch (InputMismatchException e) {
			sc.next();
			throw new EntradaInvalidaException("Entrada inválida. Esperado um texto.");
		}
	}
}
