package br.com.senaisp.bauru.prjCtrlFinanceiro;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculoFinanceiroTest {

    @Test
    @DisplayName("Deve calcular corretamente o saldo")
    void deveCalcularSaldo() {

        // Arrange
        BigDecimal receitas = new BigDecimal("1500.00");
        BigDecimal despesas = new BigDecimal("800.00");

        // Act
        BigDecimal saldo = receitas.subtract(despesas);

        // Assert
        assertEquals(
            new BigDecimal("700.00"),
            saldo
        );
    }
}
