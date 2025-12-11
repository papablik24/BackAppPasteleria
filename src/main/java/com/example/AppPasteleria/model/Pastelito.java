package com.example.AppPasteleria.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pastelitos") 
public class Pastelito {
    @Id
    private String id;

    private String categoria;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Double precioOferta;
    @Column(name = "image_url")
    private String imageUrl;
    
    // Método auxiliar para obtener la URL completa de la imagen
    @Transient
    public String getFullImageUrl() {
        if (imageUrl == null || imageUrl.isEmpty()) {
            return null;
        }
        return "http://localhost:8011/images/" + imageUrl;
    }
}
