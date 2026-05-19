package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Tarifario tarifario = new Tarifario(5);

        Estacionamento estacionamento = new Estacionamento(30, tarifario);

        int opcao;

        do {

            System.out.println("\n===== ESTACIONAMENTO =====");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saída");
            System.out.println("3 - Mostrar vagas");
            System.out.println("4 - Sair");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {

                case 1:

                    if(estacionamento.estacionamentoLotado()) {

                        System.out.println("Estacionamento lotado.");
                        break;
                    }

                    System.out.print("Placa: ");
                    String placa = scanner.nextLine();

                    if(placa.isEmpty()) {

                        System.out.println("Placa obrigatória.");
                        break;
                    }

                    System.out.print("Modelo: ");
                    String modelo = scanner.nextLine();

                    if(modelo.isEmpty()) {

                        System.out.println("Modelo obrigatório.");
                        break;
                    }

                    System.out.print("Cor: ");
                    String cor = scanner.nextLine();

                    if(cor.isEmpty()) {

                        System.out.println("Cor obrigatória.");
                        break;
                    }


                    boolean temNumero = false;

                    for(int i = 0; i < cor.length(); i++) {

                        if(Character.isDigit(cor.charAt(i))) {

                            temNumero = true;
                        }
                    }

                    if(temNumero) {

                        System.out.println("A cor não pode ter números.");
                        break;
                    }

                    System.out.print("Número da vaga: ");
                    int vaga = scanner.nextInt();
                    scanner.nextLine();

                    Veiculo veiculo = new Veiculo(placa, modelo, cor);

                    estacionamento.registrarEntrada(veiculo, vaga);

                    break;

                case 2:

                    System.out.print("Digite a placa: ");
                    String placaSaida = scanner.nextLine();

                    estacionamento.registrarSaida(placaSaida);

                    break;

                case 3:

                    estacionamento.exibirVagas();

                    break;

                case 4:

                    System.out.println("Sistema encerrado. Adeus!");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while(opcao != 4);

        scanner.close();
    }
}