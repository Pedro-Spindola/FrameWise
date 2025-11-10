package com.spindola.framewise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spindola.framewise.model.ConfiguracaoEmpresa;

public interface ConfiguracaoRepository extends JpaRepository<ConfiguracaoEmpresa, Long>{
    
}
