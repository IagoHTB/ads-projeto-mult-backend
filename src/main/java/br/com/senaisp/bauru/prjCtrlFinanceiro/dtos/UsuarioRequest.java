package br.com.senaisp.bauru.prjCtrlFinanceiro.dtos;

import br.com.senaisp.bauru.prjCtrlFinanceiro.models.enums.Perfil;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(

    @NotBlank(message = "Informe o nome")
    @Size(max = 100, message = "Nome limitado a 100 caracteres")
    String nome,

    @NotBlank(message = "Informe o e-mail")
    @Email(message = "E-mail inválido")
    @Size(max = 150, message = "E-mail limitado a 150 caracteres")
    String email,

    String senha,

    @NotNull(message = "Informe o perfil")
    Perfil perfil

) {}
