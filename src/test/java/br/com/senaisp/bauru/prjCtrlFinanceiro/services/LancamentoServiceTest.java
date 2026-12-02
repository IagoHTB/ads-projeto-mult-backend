package br.com.senaisp.bauru.prjCtrlFinanceiro.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.senaisp.bauru.prjCtrlFinanceiro.exceptions.RecursoNaoEncontradoException;
import br.com.senaisp.bauru.prjCtrlFinanceiro.models.Lancamento;
import br.com.senaisp.bauru.prjCtrlFinanceiro.repositories.CategoriaRepository;
import br.com.senaisp.bauru.prjCtrlFinanceiro.repositories.LancamentoRepository;
import br.com.senaisp.bauru.prjCtrlFinanceiro.repositories.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class LancamentoServiceTest {

    @Mock
    private LancamentoRepository lancamentos;

    @Mock
    private UsuarioRepository usuarios;

    @Mock
    private CategoriaRepository categorias;

    @InjectMocks
    private LancamentoService service;

    @Test
    @DisplayName("Não deve excluir lançamento de outro usuário")
    void naoDeveExcluirLancamentoDeOutroUsuario() {

        // Arrange: o lançamento 10 existe, mas não pertence ao usuário 1
        when(usuarios.existsById(1L)).thenReturn(true);
        when(lancamentos.findByIdAndUsuarioId(10L, 1L))
            .thenReturn(Optional.empty());

        // Act
        boolean excluido = service.excluir(1L, 10L);

        // Assert
        assertFalse(excluido);
        verify(lancamentos, never()).delete(any(Lancamento.class));
        verify(lancamentos, never()).deleteById(any());
    }

    @Test
    @DisplayName("Deve excluir o próprio lançamento")
    void deveExcluirProprioLancamento() {

        // Arrange
        Lancamento lancamento = new Lancamento();
        when(usuarios.existsById(1L)).thenReturn(true);
        when(lancamentos.findByIdAndUsuarioId(10L, 1L))
            .thenReturn(Optional.of(lancamento));

        // Act
        boolean excluido = service.excluir(1L, 10L);

        // Assert
        assertTrue(excluido);
        verify(lancamentos).delete(lancamento);
    }

    @Test
    @DisplayName("Deve retornar 'não encontrado' para lançamento de outro usuário")
    void deveNegarBuscaDeLancamentoDeOutroUsuario() {

        // Arrange
        when(usuarios.existsById(1L)).thenReturn(true);
        when(lancamentos.findByIdAndUsuarioId(10L, 1L))
            .thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(RecursoNaoEncontradoException.class,
            () -> service.buscarPorIdAndUsuarioId(10L, 1L));
    }
}
