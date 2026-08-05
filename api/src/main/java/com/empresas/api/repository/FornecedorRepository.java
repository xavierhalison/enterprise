package com.empresas.api.repository;

import com.empresas.api.entity.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
    @Query("SELECT f FROM Fornecedor f WHERE f.cpf = :documento OR f.cnpj = :documento")
    Optional<Fornecedor> findByCpfOrCnpj(@Param("documento") String documento);
}