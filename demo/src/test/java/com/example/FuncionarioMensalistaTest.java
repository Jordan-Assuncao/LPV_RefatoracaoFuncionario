package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FuncionarioMensalistaTest {

    @Test
    void deveCalcularSalarioMensalista() {
        FuncionarioMensalista funcionario = new FuncionarioMensalista();

        funcionario.setValorMes(5000);

        assertEquals(5000.0f, funcionario.calcularSalario(), 0.01f);
    }

    @Test
    void deveCalcularValeTransporteQuandoValorDosValesForMaiorQue6PorCento() {
        FuncionarioMensalista funcionario = new FuncionarioMensalista();

        funcionario.setValorMes(3000);


        assertEquals(310.0f,
                funcionario.calculaValeTransporte(200),
                0.01f);
    }

    @Test
    void deveCalcularValeTransporteQuando6PorCentoForMaiorQueValorDosVales() {
        FuncionarioMensalista funcionario = new FuncionarioMensalista();

        funcionario.setValorMes(3000);

        assertEquals(180.0f,
                funcionario.calculaValeTransporte(50),
                0.01f);
    }

    @Test
    void deveDefinirNomeEMatricula() {
        FuncionarioMensalista funcionario = new FuncionarioMensalista();

        funcionario.setNome("Maria");
        funcionario.setMatricula("0");

        assertEquals("Maria", funcionario.getNome());
        assertEquals("0", funcionario.getMatricula());
    }
}