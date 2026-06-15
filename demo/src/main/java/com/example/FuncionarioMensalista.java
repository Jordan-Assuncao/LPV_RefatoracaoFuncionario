package com.example;

public class FuncionarioMensalista extends Funcionario {

    private int valorMes;

    @Override
    public float calcularSalario() {
        return valorMes;
    }

    public void setValorMes(int valorMes) {
        this.valorMes = valorMes;
    }
}