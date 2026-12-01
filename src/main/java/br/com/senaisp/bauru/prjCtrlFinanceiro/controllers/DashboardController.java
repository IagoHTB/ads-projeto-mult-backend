package br.com.senaisp.bauru.prjCtrlFinanceiro.controllers;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.DashboardResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

	private final DashboardService service;

	public DashboardController(DashboardService service) {
		this.service = service;
	}

	@GetMapping
	public DashboardResponse resumir(
			@AuthenticationPrincipal Jwt jwt,
			@RequestParam @Min(1900) @Max(9999) int ano,
			@RequestParam @Min(1) @Max(12) int mes ) 
	{
		Long usuarioId = Long.valueOf(jwt.getSubject());
		return service.resumir(usuarioId, ano, mes);
	}
}