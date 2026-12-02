package br.com.senaisp.bauru.prjCtrlFinanceiro.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

<<<<<<< HEAD
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioSituacaoRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.UsuarioService;
=======
>>>>>>> parent of d94b34e (Merge branch 'main' of https://github.com/IagoHTB/ads-projeto-mult-backend)
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioSituacaoRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.UsuarioService;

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
    public UsuarioResponse buscarPorId(
            @PathVariable Long id) {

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