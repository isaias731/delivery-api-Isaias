package com.deliverytech.delivery.service;

import com.deliverytech.delivery.entity.Restaurante;
import com.deliverytech.delivery.repository.RestauranteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RestauranteService {
    private final RestauranteRepository repo;
    public RestauranteService(RestauranteRepository repo) { this.repo = repo; }

    public Restaurante criar(Restaurante r) { return repo.save(r); }

    public Restaurante atualizar(Long id, Restaurante novo) {
        Restaurante exist = repo.findById(id).orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
        exist.setNome(novo.getNome());
        exist.setCategoria(novo.getCategoria());
        return repo.save(exist);
    }

    public void inativar(Long id) {
        Restaurante exist = repo.findById(id).orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
        exist.setAtivo(false);
        repo.save(exist);
    }

    public List<Restaurante> listarAtivos() { return repo.findByAtivoTrue(); }

    public Optional<Restaurante> buscarPorId(Long id) { return repo.findById(id); }
}
