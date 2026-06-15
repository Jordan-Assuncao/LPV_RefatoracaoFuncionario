package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FuncionarioHoristaTest {

    @Test
    void deveCalcularSalarioHorista() {
        FuncionarioHorista funcionario = new FuncionarioHorista();

        funcionario.setNumHorasDia(8);
        funcionario.setNumDias(22);
        funcionario.setValorHora(20);

        assertEquals(3520.0f, funcionario.calcularSalario(), 0.01f);
    }

    @Test
    void deveCalcularValeTransporteQuandoValorDosValesForMaiorQue6PorCento() {
        FuncionarioHorista funcionario = new FuncionarioHorista();

        funcionario.setNumHorasDia(8);
        funcionario.setNumDias(22);
        funcionario.setValorHora(20);


        assertEquals(310.0f,
                funcionario.calculaValeTransporte(200),
                0.01f);
    }

    @Test
    void deveCalcularValeTransporteQuando6PorCentoForMaiorQueValorDosVales() {
        FuncionarioHorista funcionario = new FuncionarioHorista();

        funcionario.setNumHorasDia(8);
        funcionario.setNumDias(22);
        funcionario.setValorHora(20);


        assertEquals(211.2f,
                funcionario.calculaValeTransporte(50),
                0.01f);
    }

    @Test
    void deveDefinirNomeEMatricula() {
        FuncionarioHorista funcionario = new FuncionarioHorista();

        funcionario.setNome("Jordan");
        funcionario.setMatricula("00");

        assertEquals("Jordan", funcionario.getNome());
        assertEquals("00", funcionario.getMatricula());
    }
}