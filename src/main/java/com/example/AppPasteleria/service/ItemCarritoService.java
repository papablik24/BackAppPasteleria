package com.example.AppPasteleria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AppPasteleria.model.ItemCarrito;
import com.example.AppPasteleria.repository.ItemCarritoRepository;

@Service
public class ItemCarritoService {
    @Autowired
    private ItemCarritoRepository itemCarritoRepository;

    public List<ItemCarrito> getAllItems() {
        return itemCarritoRepository.findAll();
    }   

    public ItemCarrito saveItem(ItemCarrito itemCarrito){
        return itemCarritoRepository.save(itemCarrito);
    }

    public Optional<ItemCarrito> getItemById(Long id) {
        return itemCarritoRepository.findById(id);
    }

    public List<ItemCarrito> getItemsByCarritoId(Long carritoId) {
        return itemCarritoRepository.findByCarritoId(carritoId);
    }

    public void deleteItem(Long id){
        itemCarritoRepository.deleteById(id);
    }

    public Optional<ItemCarrito> updateItem(Long id, ItemCarrito itemCarrito) {
        return itemCarritoRepository.findById(id)
            .map(itemExiste -> {
                itemExiste.setCarrito(itemCarrito.getCarrito());
                itemExiste.setPastelito(itemCarrito.getPastelito());
                itemExiste.setCantidad(itemCarrito.getCantidad());
                return itemCarritoRepository.save(itemExiste);
            });
    }
}
