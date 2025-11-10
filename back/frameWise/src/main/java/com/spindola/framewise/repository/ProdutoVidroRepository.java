package com.spindola.framewise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spindola.framewise.model.ProdutoVidro;

@Repository
public interface ProdutoVidroRepository extends JpaRepository<ProdutoVidro, Long> {
    
}
