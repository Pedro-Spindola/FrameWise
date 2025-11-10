package com.spindola.framewise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spindola.framewise.model.ItemPedido;

@Repository
public interface ItemRepository extends JpaRepository<ItemPedido, Long>{
    
}
