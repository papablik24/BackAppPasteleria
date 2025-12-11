package com.example.AppPasteleria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AppPasteleria.model.Pastelito;
import com.example.AppPasteleria.repository.PastelitoRepository;

@Service
public class PastelitoService {
    @Autowired
    private PastelitoRepository pastelitosRepository;

    public List<Pastelito> getAllPastelitos() {
        return pastelitosRepository.findAll();
    }   

    public Pastelito savePastelito(Pastelito pastelito){
        return pastelitosRepository.save(pastelito);
    }

    public Optional<Pastelito> getPastelitoById(String id) {
        return pastelitosRepository.findById(id);
    }

    public void deletePastelito(String id){
        pastelitosRepository.deleteById(id);
    }

    public Optional<Pastelito> updatePastelito(String id, Pastelito pastelito) {
        return pastelitosRepository.findById(id)
            .map(pastelitoExiste -> {
                pastelitoExiste.setNombre(pastelito.getNombre());
                pastelitoExiste.setCategoria(pastelito.getCategoria());
                pastelitoExiste.setDescripcion(pastelito.getDescripcion());
                pastelitoExiste.setPrecio(pastelito.getPrecio());
                pastelitoExiste.setPrecioOferta(pastelito.getPrecioOferta());
                // Nota: No actualizamos imageUrl directamente porque tiene un getter @Transient
                return pastelitosRepository.save(pastelitoExiste);
            });
    }
}
