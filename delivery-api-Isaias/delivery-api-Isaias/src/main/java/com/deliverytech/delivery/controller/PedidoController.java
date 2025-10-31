package com.deliverytech.delivery.controller;

import com.deliverytech.delivery.entity.Pedido;
import com.deliverytech.delivery.entity.Cliente;
import com.deliverytech.delivery.service.ClienteService;
import com.deliverytech.delivery.service.PedidoService;
import com.deliverytech.delivery.service.RestauranteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final ClienteService clienteService;
    private final RestauranteService restauranteService;

    public PedidoController(PedidoService service, ClienteService clienteService, RestauranteService restauranteService) {
        this.service = service;
        this.clienteService = clienteService;
        this.restauranteService = restauranteService;
    }

    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido){
        // bind cliente and restaurante if sent with id only
        if (pedido.getCliente() != null && pedido.getCliente().getId() != null) {
            Cliente c = clienteService.buscarPorId(pedido.getCliente().getId())
                    .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
            pedido.setCliente(c);
        }
        if (pedido.getRestaurante() != null && pedido.getRestaurante().getId() != null) {
            var r = restauranteService.buscarPorId(pedido.getRestaurante().getId())
                    .orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
            pedido.setRestaurante(r);
        }
        Pedido criado = service.criar(pedido);
        return ResponseEntity.created(URI.create("/pedidos/" + criado.getId())).body(criado);
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Pedido>> porCliente(@PathVariable Long clienteId){
        Cliente c = clienteService.buscarPorId(clienteId).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return ResponseEntity.ok(service.porCliente(c));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(service.atualizarStatus(id, status));
    }
}
