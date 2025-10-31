package com.deliverytech.delivery.service;

import com.deliverytech.delivery.entity.Pedido;
import com.deliverytech.delivery.entity.Cliente;
import com.deliverytech.delivery.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PedidoService {
    private final PedidoRepository repo;
    public PedidoService(PedidoRepository repo) { this.repo = repo; }

    public Pedido criar(Pedido p) {
        if (p.getCliente() == null) throw new IllegalArgumentException("Cliente obrigatório");
        if (p.getRestaurante() == null) throw new IllegalArgumentException("Restaurante obrigatório");
        p.setStatus("CRIADO");
        return repo.save(p);
    }

    public Pedido atualizarStatus(Long id, String status) {
        Pedido pedido = repo.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus(status);
        return repo.save(pedido);
    }

    public List<Pedido> porCliente(Cliente cliente) {
        return repo.findByCliente(cliente);
    }
}
