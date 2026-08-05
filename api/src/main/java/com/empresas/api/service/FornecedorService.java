package com.empresas.api.service;

import com.empresas.api.entity.Fornecedor;
import com.empresas.api.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FornecedorService {
    private final FornecedorRepository repository;

    public FornecedorService(FornecedorRepository repository) {
        this.repository = repository;
    }

    public List<Fornecedor> listAll() {
        return repository.findAll();
    }

    public Fornecedor findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Fornecedor nao encontrado"));
    }

    public Fornecedor findByCpfOrCnpj(String doc) {
        return repository.findByCpfOrCnpj(doc).orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
    }

    public Fornecedor create(Fornecedor fornecedor) {
        return repository.save(fornecedor);
    }

    public Fornecedor update(Long id, Fornecedor fornecedorAtualizado) {
        Fornecedor existing = findById(id);
        existing.setCnpj(fornecedorAtualizado.getCnpj());
        existing.setCpf(fornecedorAtualizado.getCpf());
        existing.setEmail(fornecedorAtualizado.getEmail());
        existing.setEndereco(fornecedorAtualizado.getEndereco());
        existing.setNome(fornecedorAtualizado.getNome());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}