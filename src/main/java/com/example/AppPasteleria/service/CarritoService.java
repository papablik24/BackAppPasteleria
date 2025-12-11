package com.example.AppPasteleria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AppPasteleria.model.Carrito;
import com.example.AppPasteleria.repository.CarritoRepository;

@Service
public class CarritoService {
    @Autowired
    private CarritoRepository carritoRepository;

    public List<Carrito> getAllCarritos() {
        return carritoRepository.findAll();
    }   

    public Carrito saveCarrito(Carrito carrito){
        return carritoRepository.save(carrito);
    }

    public Optional<Carrito> getCarritoById(Long id) {
        return carritoRepository.findById(id);
    }

    public Optional<Carrito> getCarritoByUsuarioId(Long usuarioId) {
        return carritoRepository.findByUsuarioId(usuarioId);
    }

    public void deleteCarrito(Long id){
        carritoRepository.deleteById(id);
    }

    public Optional<Carrito> updateCarrito(Long id, Carrito carrito) {
        return carritoRepository.findById(id)
            .map(carritoExiste -> {
                carritoExiste.setUsuario(carrito.getUsuario());
                return carritoRepository.save(carritoExiste);
            });
    }
}
