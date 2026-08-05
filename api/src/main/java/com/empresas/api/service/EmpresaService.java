package com.empresas.api.service;

import com.empresas.api.entity.Empresa;
import com.empresas.api.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaService {
    private final EmpresaRepository repository;

    public EmpresaService(EmpresaRepository repository) {
        this.repository = repository;
    }

    public List<Empresa> listAll() { return repository.findAll(); }

    public Empresa findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Empresa nao encontrada"));
    }

    public Empresa create(Empresa empresa) { return repository.save(empresa); }

    public Empresa update(Long id, Empresa empresaAtualizada) {
        Empresa existing = findById(id);
        existing.setCnpj(empresaAtualizada.getCnpj());
        existing.setNomeFantasia(empresaAtualizada.getNomeFantasia());
        existing.setEndereco(empresaAtualizada.getEndereco());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}