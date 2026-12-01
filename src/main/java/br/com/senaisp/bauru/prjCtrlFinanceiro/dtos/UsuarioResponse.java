package br.com.senaisp.bauru.prjCtrlFinanceiro.dtos;

import br.com.senaisp.bauru.prjCtrlFinanceiro.models.enums.Perfil;

public record UsuarioResponse(
	    Long id,
	    String nome,
	    String email,
	    Perfil perfil,
	    Boolean ativo
	) {}