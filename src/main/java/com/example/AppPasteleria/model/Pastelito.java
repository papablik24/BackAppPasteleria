package com.example.AppPasteleria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
    private String image;
    
}
