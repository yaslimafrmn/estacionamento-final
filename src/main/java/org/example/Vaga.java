package org.example;

public class Vaga {

    private int numero;
    private boolean ocupada;
    private Veiculo veiculoEstacionado;

    public Vaga(int numero) {

        this.numero = numero;
        this.ocupada = false;
    }

    public void estacionar(Veiculo veiculo) {

        ocupada = true;
        veiculoEstacionado = veiculo;
    }

    public void liberar() {

        ocupada = false;
        veiculoEstacionado = null;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public Veiculo getVeiculoEstacionado() {
        return veiculoEstacionado;
    }
}