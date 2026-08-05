package com.empresas.api.controller;

import com.empresas.api.entity.Fornecedor;
import com.empresas.api.service.FornecedorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fornecedores")
public class FornecedorController {
    private final FornecedorService service;

    public FornecedorController(FornecedorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Fornecedor> list() {
        return service.listAll();
    }

    @GetMapping("/{doc}")
    public Fornecedor find(@PathVariable String doc) {
        return service.findByCpfOrCnpj(doc);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Fornecedor create(@Valid @RequestBody Fornecedor fornecedor) {
        return service.create(fornecedor);
    }

    @PutMapping("/{id}")
    public Fornecedor update(@PathVariable Long id, @RequestBody Fornecedor fornecedor) {
        return service.update(id, fornecedor);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}