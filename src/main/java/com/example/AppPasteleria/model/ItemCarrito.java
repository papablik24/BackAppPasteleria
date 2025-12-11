package com.example.AppPasteleria.model;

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
    private Carrito carrito;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pastelito_id")
    private Pastelito pastelito;
    
    private Integer cantidad;
}