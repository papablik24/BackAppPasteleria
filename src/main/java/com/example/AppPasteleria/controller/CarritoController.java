package com.example.AppPasteleria.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.AppPasteleria.model.Carrito;
import com.example.AppPasteleria.model.Usuario;
import com.example.AppPasteleria.service.CarritoService;
import com.example.AppPasteleria.service.UsuarioService;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {
    
    @Autowired
    private CarritoService carritoService;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/save")
    public ResponseEntity<?> saveCarrito(@RequestBody Map<String, Object> payload) {
        try {
            // Validar que venga usuarioId o userId
            Object usuarioIdObj = payload.get("usuarioId");
            if (usuarioIdObj == null) {
                usuarioIdObj = payload.get("userId");
            }
            
            if (usuarioIdObj == null) {
                return ResponseEntity.badRequest().body("Error: usuarioId es requerido");
            }
            
            Long usuarioId = Long.valueOf(usuarioIdObj.toString());
            
            if (usuarioId == 0) {
                return ResponseEntity.badRequest().body("Error: usuarioId inválido (0)");
            }
            
            Optional<Usuario> usuarioOpt = usuarioService.getUsuarioById(usuarioId);
            if (!usuarioOpt.isPresent()) {
                return ResponseEntity.badRequest().body("Error: Usuario no encontrado con ID " + usuarioId);
            }
            
            Carrito carrito = new Carrito();
            carrito.setUsuario(usuarioOpt.get());
            
            return ResponseEntity.ok(carritoService.saveCarrito(carrito));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    // GET o crear carrito por usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> getOrCreateCarritoByUsuario(@PathVariable Long usuarioId) {
        try {
            if (usuarioId == 0) {
                return ResponseEntity.badRequest().body("Error: usuarioId inválido (0). Debe iniciar sesión primero.");
            }
            
            // Buscar carrito existente
            Optional<Carrito> carritoOpt = carritoService.getCarritoByUsuarioId(usuarioId);
            if (carritoOpt.isPresent()) {
                return ResponseEntity.ok(carritoOpt.get());
            }
            
            // Si no existe, crear uno nuevo
            Optional<Usuario> usuarioOpt = usuarioService.getUsuarioById(usuarioId);
            if (!usuarioOpt.isPresent()) {
                return ResponseEntity.badRequest().body("Error: Usuario no encontrado con ID " + usuarioId);
            }
            
            Carrito nuevoCarrito = new Carrito();
            nuevoCarrito.setUsuario(usuarioOpt.get());
            return ResponseEntity.ok(carritoService.saveCarrito(nuevoCarrito));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public List<Carrito> getAllCarritos() {
        return carritoService.getAllCarritos();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCarrito(@PathVariable Long id) {
        carritoService.deleteCarrito(id);
    }

    @GetMapping("/find/{id}")
    public Optional<Carrito> getCarritoById(@PathVariable Long id) {
        return carritoService.getCarritoById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Carrito> updateCarrito(@PathVariable Long id, @RequestBody Carrito entity){
        return carritoService.updateCarrito(id, entity)
            .map(carritoUpdate -> ResponseEntity.ok(carritoUpdate))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
