package br.com.senaisp.bauru.prjCtrlFinanceiro.exceptions;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class ApiExceptionHandler {

    // 404 - usuário, categoria ou lançamento inexistente
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> naoEncontrado(RuntimeException ex) {
        return ResponseEntity.status(404).body(Map.of("erro", ex.getMessage()));
    }

    // 400 - regra de negócio / validação
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> requisicaoInvalida(RuntimeException ex) {
        return ResponseEntity.badRequest().body(Map.of("erro", ex.getMessage()));
    }

    // 400 - JSON malformado, data ou número em formato inválido
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> corpoInvalido(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("erro", "Corpo da requisição inválido (verifique JSON, datas e valores)"));
    }

    // 400 - id da rota que não é número
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> parametroInvalido(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("erro", "Parâmetro inválido: " + ex.getName()));
    }

    // 409 - conflito com restrições do banco
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> conflito(DataIntegrityViolationException ex) {
        return ResponseEntity.status(409)
                .body(Map.of("erro", "Operação viola uma restrição de integridade dos dados"));
    }

    // 401 - login com e-mail/senha inválidos (mensagem genérica de propósito).
    // Token ausente/inválido/expirado NÃO passa por aqui: o filtro do Spring Security responde antes do controller.
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, String>> credenciaisInvalidas(BadCredentialsException ex) {
        return ResponseEntity.status(401)
                .body(Map.of("erro", "Credenciais inválidas"));
    }

    // Status escolhido no Service (409 e-mail duplicado, 400 senha inválida etc.)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> statusEspecifico(ResponseStatusException ex) {
        String mensagem = ex.getReason() != null ? ex.getReason() : "Requisição inválida";
        return ResponseEntity.status(ex.getStatusCode()).body(Map.of("erro", mensagem));
    }

    // 400 - Bean Validation nos corpos (@Valid @RequestBody)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarValidacao(
            MethodArgumentNotValidException ex) {

        Map<String, String> erros = new LinkedHashMap<>();

        ex.getBindingResult()
          .getFieldErrors()
          .forEach(erro ->
              erros.putIfAbsent(
                  erro.getField(),
                  erro.getDefaultMessage()
              )
          );

        Map<String, Object> resposta = new LinkedHashMap<>();

        resposta.put("status", 400);
        resposta.put("mensagem", "Dados inválidos");
        resposta.put("erros", erros);

        return ResponseEntity.badRequest().body(resposta);
    }

    // 400 - validação de parâmetros de consulta (@RequestParam @Min/@Max)
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Map<String, Object>> tratarValidacaoParametros(
            HandlerMethodValidationException ex) {

        Map<String, Object> resposta = new LinkedHashMap<>();

        resposta.put("status", 400);
        resposta.put("mensagem", "Parâmetros da requisição inválidos");

        return ResponseEntity.badRequest().body(resposta);
    }
}
