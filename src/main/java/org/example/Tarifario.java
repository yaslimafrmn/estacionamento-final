package org.example;

public class Tarifario {

    private double valorHora;

    public Tarifario(double valorHora) {

        this.valorHora = valorHora;
    }

    public double calcularValor(long horas) {

        return horas * valorHora;
    }
}