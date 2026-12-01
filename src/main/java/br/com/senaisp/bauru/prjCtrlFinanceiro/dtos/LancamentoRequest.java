package br.com.senaisp.bauru.prjCtrlFinanceiro.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Digits;

public record LancamentoRequest(

    @NotBlank(message = "Informe a descrição")
    @Size(max = 150,
          message = "Descrição limitada a 150 caracteres")
    String descricao,

    @NotNull(message = "Informe o valor")
    @Positive(message = "O valor deve ser maior que zero")
    @Digits(integer = 10, fraction = 2,
            message = "Valor monetário inválido")
    BigDecimal valor,

    @NotNull(message = "Informe a data do lançamento")
    LocalDate dataLancamento,

    @Size(max = 500,
          message = "Observação limitada a 500 caracteres")
    String observacao,

    @NotNull(message = "Informe a categoria")
    @Positive(message = "Categoria inválida")
    Long categoriaId

) {}