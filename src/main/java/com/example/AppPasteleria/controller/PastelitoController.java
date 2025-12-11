package com.example.AppPasteleria.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; 

import com.example.AppPasteleria.model.Pastelito;
import com.example.AppPasteleria.service.PastelitoService;

@RestController
@RequestMapping("/api/pastelitos") 
public class PastelitoController {

    @Autowired
    private PastelitoService pastelitosService;
    
    @Value("${server.port:8080}")
    private String serverPort;

    // GET /api/pastelitos - Obtener todos los pastelitos con URLs completas
    @GetMapping
    public List<Pastelito> getPastelitos() {
        List<Pastelito> pastelitos = pastelitosService.getAllPastelitos();
        // Transformar las URLs de las imágenes a URLs completas
        pastelitos.forEach(p -> {
            if (p.getImageUrl() != null && !p.getImageUrl().startsWith("http")) {
                p.setImageUrl("http://localhost:" + serverPort + "/images/" + p.getImageUrl());
            }
        });
        return pastelitos;
    }
    
    @PostMapping("/save")
    public Pastelito savePastelito(@RequestBody Pastelito pastelito) {
        return pastelitosService.savePastelito(pastelito);
    }

    
    @GetMapping("/all")
    public List<Pastelito> getAllPastelitos() {
        List<Pastelito> pastelitos = pastelitosService.getAllPastelitos();
        // Transformar las URLs de las imágenes a URLs completas
        pastelitos.forEach(p -> {
            if (p.getImageUrl() != null && !p.getImageUrl().startsWith("http")) {
                p.setImageUrl("http://localhost:" + serverPort + "/images/" + p.getImageUrl());
            }
        });
        return pastelitos;
    }


    @DeleteMapping("/delete/{id}")
    public void deletePastelito(@PathVariable String id) {
        pastelitosService.deletePastelito(id);
    }

    
    @GetMapping("/find/{id}")
    public Optional<Pastelito> getPastelitoById(@PathVariable String id) {
        Optional<Pastelito> pastelito = pastelitosService.getPastelitoById(id);
        pastelito.ifPresent(p -> {
            if (p.getImageUrl() != null && !p.getImageUrl().startsWith("http")) {
                p.setImageUrl("http://localhost:" + serverPort + "/images/" + p.getImageUrl());
            }
        });
        return pastelito;
    }

 
    @PutMapping("/update/{id}")
    public ResponseEntity<Pastelito> putPastelitoById(@PathVariable String id, @RequestBody Pastelito entity){
        return pastelitosService.updatePastelito(id, entity)
            .map(pastelitoUpdate -> ResponseEntity.ok(pastelitoUpdate))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}