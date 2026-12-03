package org.example;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ServicoProduto {
    @Cacheable("produtos")
    public Produto buscarProduto(Long identificador) {
        if (identificador == 1) {
            return new Produto(identificador, "Caderno");
        }
        return null;
    }
}
