package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CodificadorSenhaTest {
    @Test
    void codificaEConfereSenha() {
        PasswordEncoder codificador = new ConfiguracaoSeguranca().codificadorSenha();
        String senha = "Senha@123";
        String senhaCodificada = codificador.encode(senha);

        assertNotEquals(senha, senhaCodificada);
        assertTrue(codificador.matches(senha, senhaCodificada));
        assertFalse(codificador.matches("senha incorreta", senhaCodificada));
    }
}
