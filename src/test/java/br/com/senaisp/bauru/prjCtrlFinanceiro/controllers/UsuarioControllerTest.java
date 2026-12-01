package br.com.senaisp.bauru.prjCtrlFinanceiro.controllers;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import br.com.senaisp.bauru.prjCtrlFinanceiro.security.SecurityConfig;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.UsuarioService;

@WebMvcTest(UsuarioController.class)
@Import(SecurityConfig.class)
@ActiveProfiles("dev")
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService service;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @Test
    @DisplayName("Deve bloquear acesso sem autenticação")
    void deveBloquearAcessoSemToken() throws Exception {

        mockMvc.perform(
            get("/usuarios")
        )
        .andExpect(status().isUnauthorized());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("Deve bloquear acesso do OPERADOR")
    void deveBloquearOperador() throws Exception {

        mockMvc.perform(
            get("/usuarios")
                .with(jwt()
                    .jwt(j -> j
                        .subject("2")
                        .claim("perfil", "OPERADOR")
                    )
                    .authorities(
                        new SimpleGrantedAuthority("ROLE_OPERADOR")
                    )
                )
        )
        .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("Deve permitir acesso do ADMIN")
    void devePermitirAdministrador() throws Exception {

        when(service.listar())
            .thenReturn(List.of());

        mockMvc.perform(
            get("/usuarios")
                .with(jwt()
                    .jwt(j -> j
                        .subject("1")
                        .claim("perfil", "ADMIN")
                    )
                    .authorities(
                        new SimpleGrantedAuthority("ROLE_ADMIN")
                    )
                )
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray());

        verify(service).listar();
    }
}
