package br.com.senaisp.bauru.prjCtrlFinanceiro.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.LancamentoRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.LancamentoResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.LancamentoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/lancamentos")
public class LancamentoController {
    private final LancamentoService service;
    public LancamentoController(LancamentoService service) {
        this.service = service;
    }
    @GetMapping
    public List<LancamentoResponse> listar(@AuthenticationPrincipal Jwt jwt) {
        return service.listar(Long.valueOf(jwt.getSubject()));
    }
  
    @PostMapping
    public ResponseEntity<LancamentoResponse> cadastrar(
    		@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody LancamentoRequest dados) {
        return ResponseEntity.status(201).body(service.cadastrar(Long.valueOf(jwt.getSubject()), dados));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<LancamentoResponse> buscarPorIdAndUsuarioId(
    		@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return ResponseEntity.status(200).body(service.buscarPorIdAndUsuarioId(id, Long.valueOf(jwt.getSubject())));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<LancamentoResponse> atualizar(
    		@AuthenticationPrincipal Jwt jwt, @PathVariable Long id,@Valid @RequestBody LancamentoRequest dados) {
    return ResponseEntity.status(200).body(service.alterar(Long.valueOf(jwt.getSubject()), id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LancamentoResponse> apagar(
    		@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        boolean excluida = service.excluir(Long.valueOf(jwt.getSubject()), id);
        if (!excluida) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }   
}

