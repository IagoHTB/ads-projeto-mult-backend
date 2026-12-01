package br.com.senaisp.bauru.prjCtrlFinanceiro.services;

import java.math.BigDecimal;
import java.time.YearMonth;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.DashboardResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.models.Lancamento;
import br.com.senaisp.bauru.prjCtrlFinanceiro.repositories.LancamentoRepository;

@Service
public class DashboardService {

    private final LancamentoRepository repository;

    public DashboardService(
            LancamentoRepository repository) {

        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public DashboardResponse resumir(
            Long usuarioId, int ano, int mes) {

        YearMonth periodo = YearMonth.of(ano, mes);

        var lancamentos =
            repository.findByUsuarioIdAndDataLancamentoBetween(
                usuarioId,
                periodo.atDay(1),
                periodo.atEndOfMonth()
            );

        BigDecimal receitas = BigDecimal.ZERO;
        BigDecimal despesas = BigDecimal.ZERO;

        for (Lancamento lancamento : lancamentos) {

            switch (lancamento.getCategoria().getTipo()) {

                case RECEITA ->
                    receitas = receitas.add(
                        lancamento.getValor()
                    );

                case DESPESA ->
                    despesas = despesas.add(
                        lancamento.getValor()
                    );
            }
        }

        return new DashboardResponse(
            receitas,
            despesas,
            receitas.subtract(despesas)
        );
    }
}