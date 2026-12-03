package org.example;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ServicoAdministrativo {
    @PreAuthorize("hasRole('ADMIN')")
    public String consultarAdministracao() {
        return "Acesso permitido ao administrador";
    }
}
