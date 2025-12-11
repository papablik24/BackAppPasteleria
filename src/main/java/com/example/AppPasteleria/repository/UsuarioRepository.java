package com.example.AppPasteleria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AppPasteleria.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
}
