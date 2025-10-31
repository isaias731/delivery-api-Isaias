package com.deliverytech.delivery.service;

import com.deliverytech.delivery.entity.Cliente;
import com.deliverytech.delivery.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {
    private final ClienteRepository repo;
    public ClienteService(ClienteRepository repo) { this.repo = repo; }

    public Cliente criar(Cliente c) {
        if (repo.findByEmail(c.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        return repo.save(c);
    }

    public Cliente atualizar(Long id, Cliente novo) {
        Cliente exist = repo.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        exist.setNome(novo.getNome());
        exist.setEmail(novo.getEmail());
        return repo.save(exist);
    }

    public void inativar(Long id) {
        Cliente exist = repo.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        exist.setAtivo(false);
        repo.save(exist);
    }

    public List<Cliente> listarAtivos() {
        return repo.findByAtivoTrue();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repo.findById(id);
    }
}
