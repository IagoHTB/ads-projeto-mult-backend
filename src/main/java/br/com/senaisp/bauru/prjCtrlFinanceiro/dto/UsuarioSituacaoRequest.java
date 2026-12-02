package br.com.senaisp.bauru.prjCtrlFinanceiro.dto;

import jakarta.validation.constraints.NotNull;

public record UsuarioSituacaoRequest(

    @NotNull(message = "Informe a situação")
    Boolean ativo

) {}
