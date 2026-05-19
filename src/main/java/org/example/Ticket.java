package org.example;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {

    private Veiculo veiculo;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSaida;
    private int numeroVaga;

    public Ticket(Veiculo veiculo, int numeroVaga) {

        this.veiculo = veiculo;
        this.numeroVaga = numeroVaga;
        this.horaEntrada = LocalDateTime.now();
    }

    public void registrarSaida() {

        horaSaida = LocalDateTime.now();
    }

    public long calcularHoras() {

        long horas = Duration.between(horaEntrada, horaSaida).toHours();

        if(horas == 0) {
            horas = 1;
        }

        return horas;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public int getNumeroVaga() {
        return numeroVaga;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalDateTime getHoraSaida() {
        return horaSaida;
    }
}