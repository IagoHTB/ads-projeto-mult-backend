package br.com.senaisp.bauru.prjCtrlFinanceiro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.DashboardResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.models.Categoria;
import br.com.senaisp.bauru.prjCtrlFinanceiro.models.Lancamento;
import br.com.senaisp.bauru.prjCtrlFinanceiro.models.enums.TipoLancamento;
import br.com.senaisp.bauru.prjCtrlFinanceiro.repositories.LancamentoRepository;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.DashboardService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DashboardServiceTest {

    @Mock
    private LancamentoRepository repository;

    @InjectMocks
    private DashboardService service;

    @Test
    @DisplayName("Deve retornar valores zerados sem lançamentos")
    void deveRetornarDashboardVazio() {

        // Arrange
        Long usuarioId = 1L;

        LocalDate inicio = LocalDate.of(2026, 11, 1);
        LocalDate fim = LocalDate.of(2026, 11, 30);

        when(repository
            .findByUsuarioIdAndDataLancamentoBetween(
                usuarioId, inicio, fim
            ))
            .thenReturn(List.of());

        // Act
        DashboardResponse resultado =
            service.resumir(usuarioId, 2026, 11);

        // Assert
        assertEquals(
            BigDecimal.ZERO,
            resultado.totalReceitas()
        );

        assertEquals(
            BigDecimal.ZERO,
            resultado.totalDespesas()
        );

        assertEquals(
            BigDecimal.ZERO,
            resultado.saldo()
        );

        verify(repository)
            .findByUsuarioIdAndDataLancamentoBetween(
                usuarioId, inicio, fim
            );
    }
    @Test
    @DisplayName("Deve consolidar receitas e despesas")
    void deveConsolidarLancamentos() {

        // Arrange
        Categoria categoriaReceita = new Categoria();
        categoriaReceita.setTipo(TipoLancamento.RECEITA);

        Categoria categoriaDespesa = new Categoria();
        categoriaDespesa.setTipo(TipoLancamento.DESPESA);

        Lancamento receita = new Lancamento();
        receita.setCategoria(categoriaReceita);
        receita.setValor(new BigDecimal("2000.00"));

        Lancamento despesa = new Lancamento();
        despesa.setCategoria(categoriaDespesa);
        despesa.setValor(new BigDecimal("750.00"));

        when(repository
            .findByUsuarioIdAndDataLancamentoBetween(
                1L,
                LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 30)
            ))
            .thenReturn(List.of(receita, despesa));

        // Act
        DashboardResponse resultado =
            service.resumir(1L, 2026, 11);

        // Assert
        assertEquals(
            new BigDecimal("2000.00"),
            resultado.totalReceitas()
        );

        assertEquals(
            new BigDecimal("750.00"),
            resultado.totalDespesas()
        );

        assertEquals(
            new BigDecimal("1250.00"),
            resultado.saldo()
        );
    }
}