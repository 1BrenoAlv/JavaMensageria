package org.example;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public/produtos")
public class ControladorProduto {
    private final ServicoProduto servicoProduto;

    public ControladorProduto(ServicoProduto servicoProduto) {
        this.servicoProduto = servicoProduto;
    }

    @Operation(summary = "Busca um produto pelo identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto encontrado"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    @GetMapping("/{identificador}")
    public ResponseEntity<Produto> buscarProduto(@PathVariable Long identificador) {
        Produto produto = servicoProduto.buscarProduto(identificador);
        return produto == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(produto);
    }
}
