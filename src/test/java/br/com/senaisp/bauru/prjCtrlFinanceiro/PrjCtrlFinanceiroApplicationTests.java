package br.com.senaisp.bauru.prjCtrlFinanceiro;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// "dev" mantém a configuração de segurança; "test" troca o banco para target/financeiro-test.db
@SpringBootTest
@ActiveProfiles({"dev", "test"})
class PrjCtrlFinanceiroApplicationTests {

	@Test
	void contextLoads() {
	}

}
