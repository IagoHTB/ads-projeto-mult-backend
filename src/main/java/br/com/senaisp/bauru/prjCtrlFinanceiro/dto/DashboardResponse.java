package br.com.senaisp.bauru.prjCtrlFinanceiro.dto;

import java.math.BigDecimal;

public record DashboardResponse(
    BigDecimal totalReceitas,
    BigDecimal totalDespesas,
    BigDecimal saldo
) {}
