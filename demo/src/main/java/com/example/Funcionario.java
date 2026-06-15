package com.example;

public abstract class Funcionario {

    private String nome;
    private String matricula;

    public float calculaValeTransporte(float pQtdeVales) {
        float salarioPercentualVale = calcularSalario() * (float) 0.06;

        if (pQtdeVales * 1.55 > salarioPercentualVale) {
            return pQtdeVales * (float) 1.55;
        } else {
            return salarioPercentualVale;
        }
    }
    public abstract float calcularSalario();

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}