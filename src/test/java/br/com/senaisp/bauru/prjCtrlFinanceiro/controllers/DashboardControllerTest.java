package br.com.senaisp.bauru.prjCtrlFinanceiro.controllers;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import br.com.senaisp.bauru.prjCtrlFinanceiro.dtos.DashboardResponse;
import br.com.senaisp.bauru.prjCtrlFinanceiro.security.SecurityConfig;
import br.com.senaisp.bauru.prjCtrlFinanceiro.services.DashboardService;

@WebMvcTest(DashboardController.class)
@Import(SecurityConfig.class)
@ActiveProfiles("dev")
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DashboardService service;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @Test
    void deveBloquearRequisicaoSemToken()
            throws Exception {

        mockMvc.perform(
            get("/dashboard")
                .param("ano", "2026")
                .param("mes", "11")
        )
        .andExpect(status().isUnauthorized());
    }

    @Test
    void devePermitirUsuarioAutenticado()
            throws Exception {

        when(service.resumir(1L, 2026, 11))
            .thenReturn(new DashboardResponse(
                new BigDecimal("2000.00"),
                new BigDecimal("500.00"),
                new BigDecimal("1500.00")
            ));

        mockMvc.perform(
            get("/dashboard")
                .param("ano", "2026")
                .param("mes", "11")
                .with(jwt().jwt(j ->
                    j.subject("1")
                ))
        )
        .andExpect(status().isOk())
        .andExpect(
            jsonPath("$.saldo").value(1500.00)
        );
    }
}
