package com.spindola.framewise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spindola.framewise.model.ProdutoPerfil;

@Repository
public interface ProdutoPerfilRepository extends JpaRepository<ProdutoPerfil, Long> {

}
