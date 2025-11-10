package com.spindola.framewise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spindola.framewise.model.ProdutoPuxador;

@Repository
public interface ProdutoPuxadorRepository extends JpaRepository<ProdutoPuxador, Long> {

}
