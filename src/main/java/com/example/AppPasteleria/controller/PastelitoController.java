package com.example.AppPasteleria.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; 

import com.example.AppPasteleria.model.Pastelito;
import com.example.AppPasteleria.service.PastelitoService;

@RestController
@RequestMapping("/api/productos") 
public class PastelitoController {

    @Autowired
    private PastelitoService pastelitosService;

    
    @PostMapping("/save")
    public Pastelito savePastelito(@RequestBody Pastelito pastelito) {
        return pastelitosService.savePastelito(pastelito);
    }

    
    @GetMapping("/all")
    public List<Pastelito> getAllPastelitos() {
        return pastelitosService.getAllPastelitos();
    }


    @DeleteMapping("/delete/{id}")
    public void deletePastelito(@PathVariable String id) {
        pastelitosService.deletePastelito(id);
    }

    
    @GetMapping("/find/{id}")
    public Optional<Pastelito> getPastelitoById(@PathVariable String id) {
        return pastelitosService.getPastelitoById(id);
    }

 
    @PutMapping("/update/{id}")
    public ResponseEntity<Pastelito> putPastelitoById(@PathVariable String id, @RequestBody Pastelito entity){
        return pastelitosService.updatePastelito(id, entity)
            .map(pastelitoUpdate -> ResponseEntity.ok(pastelitoUpdate))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}