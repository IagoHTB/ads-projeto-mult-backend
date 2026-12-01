package br.com.senaisp.bauru.prjCtrlFinanceiro.dtos;

import java.math.BigDecimal;

public record DashboardResponse(
    BigDecimal totalReceitas,
    BigDecimal totalDespesas,
    BigDecimal saldo
) {}