package com.empresas.api.controller;

import com.empresas.api.entity.Empresa;
import com.empresas.api.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {
    private final EmpresaService service;

    public EmpresaController(EmpresaService service) { this.service = service; }

    @GetMapping
    public List<Empresa> list() {return  service.listAll();}

    @GetMapping("/{id}")
    public Empresa find(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Empresa create(@Valid @RequestBody Empresa empresa) {
        return service.create(empresa);
    }

    @PutMapping("/{id}")
    public Empresa update(@PathVariable Long id, @RequestBody Empresa empresa) {
        return service.update(id, empresa);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {service.delete(id);}

}