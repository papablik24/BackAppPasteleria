package com.example.AppPasteleria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AppPasteleria.model.Pastelito;

public interface PastelitoRepository  extends JpaRepository<Pastelito, String>{
    
}
