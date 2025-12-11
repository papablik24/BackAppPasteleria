package com.example.AppPasteleria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AppPasteleria.model.ItemCarrito;

public interface ItemCarritoRepository extends JpaRepository<ItemCarrito, Long> {
    List<ItemCarrito> findByCarritoId(Long carritoId);
}
