package com.example;

public class FuncionarioHorista extends Funcionario {

    private int numHorasDia;
    private int numDias;
    private int valorHora;

    @Override
    public float calcularSalario() {
        return numHorasDia * numDias * valorHora;
    }

    public void setNumHorasDia(int numHorasDia) {
        this.numHorasDia = numHorasDia;
    }

    public void setNumDias(int numDias) {
        this.numDias = numDias;
    }

    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }

    public int getNumHorasDia() {
        return numHorasDia;
    }
}