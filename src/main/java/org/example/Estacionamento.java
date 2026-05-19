package org.example;

import java.util.ArrayList;

public class Estacionamento {

    private ArrayList<Vaga> vagas;
    private ArrayList<Ticket> ticketsAbertos;
    private Tarifario tarifario;

    public Estacionamento(int quantidadeVagas, Tarifario tarifario) {

        this.tarifario = tarifario;

        vagas = new ArrayList<>();
        ticketsAbertos = new ArrayList<>();

        for(int i = 1; i <= quantidadeVagas; i++) {

            vagas.add(new Vaga(i));
        }
    }

    public void registrarEntrada(Veiculo veiculo, int numeroVaga) {

        for(Ticket ticket : ticketsAbertos) {

            if(ticket.getVeiculo().getPlaca().equalsIgnoreCase(veiculo.getPlaca())) {

                System.out.println("Esse veículo já está estacionado.");
                return;
            }
        }

        for(Vaga vaga : vagas) {

            if(vaga.getNumero() == numeroVaga) {

                if(vaga.isOcupada()) {

                    System.out.println("Vaga ocupada.");
                    return;
                }

                vaga.estacionar(veiculo);

                Ticket ticket = new Ticket(veiculo, numeroVaga);

                ticketsAbertos.add(ticket);

                System.out.println("Entrada registrada.");
                return;
            }
        }

        System.out.println("Vaga não encontrada.");
    }

    public void registrarSaida(String placa) {

        Ticket ticketEncontrado = null;

        for(Ticket ticket : ticketsAbertos) {

            if(ticket.getVeiculo().getPlaca().equalsIgnoreCase(placa)) {

                ticketEncontrado = ticket;
            }
        }

        if(ticketEncontrado == null) {

            System.out.println("Veículo não encontrado.");
            return;
        }

        ticketEncontrado.registrarSaida();

        long horas = ticketEncontrado.calcularHoras();

        double valor = tarifario.calcularValor(horas);

        // libera vaga
        for(Vaga vaga : vagas) {

            if(vaga.getNumero() == ticketEncontrado.getNumeroVaga()) {

                vaga.liberar();
            }
        }

        ticketsAbertos.remove(ticketEncontrado);

        System.out.println("Hora de entrada: " + ticketEncontrado.getHoraEntrada());
        System.out.println("Hora de saída: " + ticketEncontrado.getHoraSaida());
        System.out.println("Tempo: " + horas + " hora(s)");
        System.out.println("Valor: R$ " + valor);
    }

    public void exibirVagas() {

        for(Vaga vaga : vagas) {

            if(vaga.isOcupada()) {

                Veiculo veiculo = vaga.getVeiculoEstacionado();

                System.out.println(
                        "Vaga " + vaga.getNumero()
                                + " - OCUPADA"
                                + " | Placa: " + veiculo.getPlaca()
                                + " | Modelo: " + veiculo.getModelo()
                                + " | Cor: " + veiculo.getCor()
                );

            } else {

                System.out.println("Vaga " + vaga.getNumero() + " - LIVRE");
            }
        }
    }

    public boolean estacionamentoLotado() {

        for(Vaga vaga : vagas) {

            if(!vaga.isOcupada()) {

                return false;
            }
        }

        return true;
    }
}