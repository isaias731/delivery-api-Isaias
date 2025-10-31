package com.deliverytech.delivery.service;

import com.deliverytech.delivery.entity.Produto;
import com.deliverytech.delivery.entity.Restaurante;
import com.deliverytech.delivery.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProdutoService {
    private final ProdutoRepository repo;
    public ProdutoService(ProdutoRepository repo) { this.repo = repo; }

    public Produto criar(Produto p) {
        if (p.getPreco() == null || p.getPreco() <= 0) throw new IllegalArgumentException("Preço inválido");
        return repo.save(p);
    }

    public Produto atualizar(Long id, Produto novo) {
        Produto exist = repo.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        exist.setNome(novo.getNome());
        exist.setPreco(novo.getPreco());
        exist.setDisponivel(novo.isDisponivel());
        return repo.save(exist);
    }

    public List<Produto> porRestaurante(Restaurante restaurante) {
        return repo.findByRestaurante(restaurante);
    }

    public Optional<Produto> buscarPorId(Long id) { return repo.findById(id); }
}
