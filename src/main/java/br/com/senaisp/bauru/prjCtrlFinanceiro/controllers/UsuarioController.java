package br.com.senaisp.bauru.prjCtrlFinanceiro.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioSituacaoRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.UsuarioService;
import jakarta.validation.Valid;

// Gerenciar usuários é uma atividade administrativa: a classe inteira exige ADMIN
@RestController
@RequestMapping("/usuarios")
@PreAuthorize("hasRole('ADMIN')")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public UsuarioResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> cadastrar(
            @Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(service.cadastrar(request));
    }

    @PutMapping("/{id}")
    public UsuarioResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/situacao")
    public UsuarioResponse alterarSituacao(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioSituacaoRequest request) {
        return service.alterarSituacao(id, request);
    }
}
