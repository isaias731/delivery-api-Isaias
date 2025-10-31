package com.deliverytech.delivery.controller;

import com.deliverytech.delivery.entity.Produto;
import com.deliverytech.delivery.entity.Restaurante;
import com.deliverytech.delivery.service.ProdutoService;
import com.deliverytech.delivery.service.RestauranteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;
    private final RestauranteService restauranteService;

    public ProdutoController(ProdutoService service, RestauranteService restauranteService) {
        this.service = service;
        this.restauranteService = restauranteService;
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@RequestBody Produto produto) {
        // ensure restaurante exists if provided with id
        if (produto.getRestaurante() != null && produto.getRestaurante().getId() != null) {
            var r = restauranteService.buscarPorId(produto.getRestaurante().getId())
                    .orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
            produto.setRestaurante(r);
        }
        Produto criado = service.criar(produto);
        return ResponseEntity.created(URI.create("/produtos/" + criado.getId())).body(criado);
    }

    @GetMapping
    public List<Produto> listar() { return service.porRestaurante(null); }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable Long id) {
        return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
