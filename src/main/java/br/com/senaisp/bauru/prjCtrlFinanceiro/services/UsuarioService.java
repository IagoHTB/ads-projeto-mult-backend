package br.com.senaisp.bauru.prjCtrlFinanceiro.services;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.UsuarioSituacaoRequest;
import br.com.senaisp.bauru.prjCtrlFinanceiro.exceptions.RecursoNaoEncontradoException;
import br.com.senaisp.bauru.prjCtrlFinanceiro.models.Usuario;
import br.com.senaisp.bauru.prjCtrlFinanceiro.repositories.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail(),
                usuario.getPerfil(), usuario.getAtivo());
    }

    private Usuario localizar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        return toResponse(localizar(id));
    }

    @Transactional
    public UsuarioResponse cadastrar(UsuarioRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (repository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }

        if (request.senha() == null || request.senha().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe a senha");
        }
        validarSenha(request.senha());

        Usuario usuario = new Usuario();
        usuario.setNome(request.nome());
        usuario.setEmail(email);
        usuario.setSenhaHash(passwordEncoder.encode(request.senha()));
        usuario.setPerfil(request.perfil());
        usuario.setAtivo(true);

        return toResponse(repository.save(usuario));
    }

    @Transactional
    public UsuarioResponse atualizar(Long id, UsuarioRequest request) {
        Usuario usuario = localizar(id);

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (repository.existsByEmailAndIdNot(email, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }

        usuario.setNome(request.nome());
        usuario.setEmail(email);
        usuario.setPerfil(request.perfil());

        // Senha opcional na alteração: se não vier, preserva o hash atual
        if (request.senha() != null && !request.senha().isEmpty()) {
            validarSenha(request.senha());
            usuario.setSenhaHash(passwordEncoder.encode(request.senha()));
        }

        return toResponse(repository.save(usuario));
    }

    @Transactional
    public UsuarioResponse alterarSituacao(Long id, UsuarioSituacaoRequest request) {
        Usuario usuario = localizar(id);

        if (request.ativo() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe a situação do usuário");
        }

        usuario.setAtivo(request.ativo());

        return toResponse(repository.save(usuario));
    }

    private void validarSenha(String senha) {
        if (senha == null || senha.isBlank() || senha.length() < 8
                || senha.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A senha deve possuir pelo menos 8 caracteres e no máximo 72 bytes");
        }
    }
}
