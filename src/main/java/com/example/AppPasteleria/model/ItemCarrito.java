package com.example.AppPasteleria.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "item_carrito")
public class ItemCarrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "carrito_id")
    @JsonIgnoreProperties({"usuario"})
    private Carrito carrito;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pastelito_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Pastelito pastelito;
    
    @Column(name = "nombre_pastelito")
    private String nombrePastelito;
    
    private Integer cantidad;
    
    @PrePersist
    @PreUpdate
    private void sincronizarNombrePastelito() {
        if (pastelito != null) {
            this.nombrePastelito = pastelito.getNombre();
        }
    }
}