package com.example.AppPasteleria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AppPasteleria.model.Usuario;
import com.example.AppPasteleria.repository.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }   

    public Usuario saveUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> getUsuarioById(Long id) {
        return usuarioRepository.findById(id);
    }

    public void deleteUsuario(Long id){
        usuarioRepository.deleteById(id);
    }

    public Optional<Usuario> updateUsuario(Long id, Usuario usuario) {
        return usuarioRepository.findById(id)
            .map(usuarioExiste -> {
                usuarioExiste.setNombre(usuario.getNombre());
                usuarioExiste.setApellido(usuario.getApellido());
                usuarioExiste.setEmail(usuario.getEmail());
                usuarioExiste.setContrasena(usuario.getContrasena());
                return usuarioRepository.save(usuarioExiste);
            });
    }

    public Optional<Usuario> login(String email, String contrasena) {
        return usuarioRepository.findAll().stream()
            .filter(u -> u.getEmail().equals(email) && u.getContrasena().equals(contrasena))
            .findFirst();
    }
}
