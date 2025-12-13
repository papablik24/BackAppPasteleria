package com.example.AppPasteleria.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.AppPasteleria.model.Carrito;
import com.example.AppPasteleria.model.ItemCarrito;
import com.example.AppPasteleria.model.Pastelito;
import com.example.AppPasteleria.service.CarritoService;
import com.example.AppPasteleria.service.ItemCarritoService;
import com.example.AppPasteleria.service.PastelitoService;

@RestController
@RequestMapping("/api/item-carrito")
public class ItemCarritoController {
    
    @Autowired
    private ItemCarritoService itemCarritoService;

    @Autowired
    private CarritoService carritoService;

    @Autowired
    private PastelitoService pastelitoService;

    @PostMapping("/save")
    public ResponseEntity<?> saveItem(@RequestBody Map<String, Object> payload) {
        try {
            // Log para debug
            System.out.println("📦 Payload recibido: " + payload);
            
            // Validar que vengan los datos necesarios
            if (!payload.containsKey("carritoId") && !payload.containsKey("carrito_id")) {
                return ResponseEntity.badRequest().body("Error: carritoId es requerido");
            }
            if (!payload.containsKey("pastelitoId") && !payload.containsKey("pastelito_id") && !payload.containsKey("productoId")) {
                return ResponseEntity.badRequest().body("Error: pastelitoId es requerido");
            }
            if (!payload.containsKey("cantidad")) {
                return ResponseEntity.badRequest().body("Error: cantidad es requerida");
            }
            
            // Obtener IDs con múltiples posibles nombres
            Object carritoIdObj = payload.get("carritoId");
            if (carritoIdObj == null) carritoIdObj = payload.get("carrito_id");
            
            Object pastelitoIdObj = payload.get("pastelitoId");
            if (pastelitoIdObj == null) pastelitoIdObj = payload.get("pastelito_id");
            if (pastelitoIdObj == null) pastelitoIdObj = payload.get("productoId");
            
            Long carritoId = Long.valueOf(carritoIdObj.toString());
            String pastelitoId = pastelitoIdObj.toString();
            Integer cantidad = Integer.valueOf(payload.get("cantidad").toString());
            
            System.out.println("🔍 Buscando - CarritoID: " + carritoId + ", PastelitoID: " + pastelitoId + ", Cantidad: " + cantidad);

            Optional<Carrito> carritoOpt = carritoService.getCarritoById(carritoId);
            if (!carritoOpt.isPresent()) {
                System.out.println("❌ Carrito no encontrado con ID: " + carritoId);
                return ResponseEntity.badRequest().body("Error: Carrito no encontrado con ID " + carritoId);
            }

            Optional<Pastelito> pastelitoOpt = pastelitoService.getPastelitoById(pastelitoId);
            if (!pastelitoOpt.isPresent()) {
                System.out.println("❌ Pastelito no encontrado con ID: " + pastelitoId);
                return ResponseEntity.badRequest().body("Error: Pastelito no encontrado con ID " + pastelitoId);
            }

            ItemCarrito itemCarrito = new ItemCarrito();
            itemCarrito.setCarrito(carritoOpt.get());
            itemCarrito.setPastelito(pastelitoOpt.get());
            itemCarrito.setCantidad(cantidad);

            ItemCarrito saved = itemCarritoService.saveItem(itemCarrito);
            System.out.println("✅ Item guardado exitosamente - ID: " + saved.getId());
            
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            System.out.println("❌ Error guardando item: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public List<com.example.AppPasteleria.model.ItemCarrito> getAllItems() {
        return itemCarritoService.getAllItems();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteItem(@PathVariable Long id) {
        itemCarritoService.deleteItem(id);
    }

    @GetMapping("/find/{id}")
    public Optional<com.example.AppPasteleria.model.ItemCarrito> getItemById(@PathVariable Long id) {
        return itemCarritoService.getItemById(id);
    }

    @GetMapping("/carrito/{carritoId}")
    public List<com.example.AppPasteleria.model.ItemCarrito> getItemsByCarrito(@PathVariable Long carritoId) {
        List<com.example.AppPasteleria.model.ItemCarrito> items = itemCarritoService.getItemsByCarritoId(carritoId);
        
        // Filtrar items con pastelito null y eliminarlos
        items.removeIf(item -> {
            if (item.getPastelito() == null) {
                System.out.println("⚠️ Eliminando item corrupto con ID: " + item.getId());
                itemCarritoService.deleteItem(item.getId());
                return true;
            }
            return false;
        });
        
        System.out.println("📋 Items válidos del carrito " + carritoId + ": " + items.size());
        return items;
    }

    // Endpoint para limpiar items corruptos
    @DeleteMapping("/carrito/{carritoId}/clean")
    public ResponseEntity<?> cleanCorruptedItems(@PathVariable Long carritoId) {
        try {
            List<com.example.AppPasteleria.model.ItemCarrito> items = itemCarritoService.getItemsByCarritoId(carritoId);
            int deletedCount = 0;
            
            for (com.example.AppPasteleria.model.ItemCarrito item : items) {
                if (item.getPastelito() == null || item.getCarrito() == null) {
                    itemCarritoService.deleteItem(item.getId());
                    deletedCount++;
                }
            }
            
            System.out.println("🧹 Items corruptos eliminados: " + deletedCount);
            return ResponseEntity.ok("Items corruptos eliminados: " + deletedCount);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<com.example.AppPasteleria.model.ItemCarrito> updateItem(@PathVariable Long id, @RequestBody com.example.AppPasteleria.model.ItemCarrito entity){
        return itemCarritoService.updateItem(id, entity)
            .map(itemUpdate -> ResponseEntity.ok(itemUpdate))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Endpoint específico para actualizar solo la cantidad
    @PutMapping("/update-cantidad/{id}")
    public ResponseEntity<?> updateCantidad(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        try {
            if (!payload.containsKey("cantidad")) {
                return ResponseEntity.badRequest().body("Error: cantidad es requerida");
            }
            
            Integer nuevaCantidad = Integer.valueOf(payload.get("cantidad").toString());
            
            if (nuevaCantidad <= 0) {
                return ResponseEntity.badRequest().body("Error: cantidad debe ser mayor a 0");
            }
            
            System.out.println("🔄 Actualizando cantidad del item " + id + " a: " + nuevaCantidad);
            
            Optional<ItemCarrito> itemOpt = itemCarritoService.getItemById(id);
            if (!itemOpt.isPresent()) {
                System.out.println("❌ Item no encontrado con ID: " + id);
                return ResponseEntity.notFound().build();
            }
            
            ItemCarrito item = itemOpt.get();
            item.setCantidad(nuevaCantidad);
            ItemCarrito updated = itemCarritoService.saveItem(item);
            
            System.out.println("✅ Cantidad actualizada exitosamente - Nueva cantidad: " + updated.getCantidad());
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            System.out.println("❌ Error actualizando cantidad: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}
